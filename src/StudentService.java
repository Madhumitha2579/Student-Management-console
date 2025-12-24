import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.util.Scanner;

public class StudentService {

    MongoDatabase db = MongoDBConnection.getConnection();
    MongoCollection<Document> collection = db.getCollection("students");

    // -------- DUPLICATE ID CHECK --------
    public boolean isDuplicateId(String id) {
        return collection.find(new Document("id", id)).first() != null;
    }

    // -------- ADD --------
    public void addStudent(Student s) {
        Document d = new Document("id", s.getId())
                .append("name", s.getName())
                .append("age", s.getAge())
                .append("dept", s.getDept())
                .append("email", s.getEmail());
        collection.insertOne(d);
        System.out.println("✅ Student Added");
    }

    // -------- VIEW --------
    public void viewStudents() {
        MongoCursor<Document> cur = collection.find().iterator();
        if (!cur.hasNext()) {
            System.out.println("❌ No students found");
            return;
        }
        while (cur.hasNext()) print(cur.next());
    }

    // -------- SEARCH BY ID --------
    public void searchStudent(String id) {
        Document d = collection.find(new Document("id", id)).first();
        if (d == null) System.out.println("❌ Student not found");
        else print(d);
    }

    // -------- SEARCH BY DEPT --------
    public void searchByDepartment(String dept) {
        MongoCursor<Document> cur = collection.find(new Document("dept", dept)).iterator();
        if (!cur.hasNext()) {
            System.out.println("❌ No students in this department");
            return;
        }
        while (cur.hasNext()) print(cur.next());
    }

    // -------- UPDATE MULTIPLE --------
    public void updateMultiple(String id, int opt, Scanner sc) {
        Document filter = new Document("id", id);
        Document update = new Document();

        switch (opt) {
            case 1:
                System.out.print("New Name: ");
                update.append("name", sc.nextLine());
                break;
            case 2:
                System.out.print("New Age: ");
                update.append("age", Integer.parseInt(sc.nextLine()));
                break;
            case 3:
                System.out.print("New Department: ");
                update.append("dept", sc.nextLine());
                break;
            case 4:
                System.out.print("New Email: ");
                update.append("email", sc.nextLine());
                break;
            default:
                System.out.println("❌ Invalid option");
                return;
        }

        if (collection.updateOne(filter, new Document("$set", update)).getMatchedCount() == 0)
            System.out.println("❌ Student not found");
        else
            System.out.println("✅ Updated Successfully");
    }

    // -------- DELETE --------
    public void deleteStudent(String id) {
        if (collection.deleteOne(new Document("id", id)).getDeletedCount() == 0)
            System.out.println("❌ Student not found");
        else
            System.out.println("✅ Deleted Successfully");
    }

    // -------- PRINT --------
    private void print(Document d) {
        System.out.println("---------------------------");
        System.out.println("ID    : " + d.getString("id"));
        System.out.println("Name  : " + d.getString("name"));
        System.out.println("Age   : " + d.getInteger("age"));
        System.out.println("Dept  : " + d.getString("dept"));
        System.out.println("Email : " + d.getString("email"));
    }
}
