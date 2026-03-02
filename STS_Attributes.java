package Module_3;

public class STS_Attributes {
    String name;
        int marks;
        void display() {
            System.out.println("Name: " + name);
            System.out.println("Marks: " + marks);
        }
        public static void main(String[] args) {
            STS_Attributes s1 = new STS_Attributes();
            s1.name = "Ravi";
            s1.marks = 100;
            s1.display();
        }
    }

