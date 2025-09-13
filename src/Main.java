
public class Main {
    public static void main(String[] args) {
        ActionDemo actionDemo = new ActionDemo();
    }
}
class Student {
    String id = "123456789";
    String name = "Peter";
    public Student(String id, String name) {
        System.out.println("THis is Student constructor");
    }
}

class GradStudent extends Student {
    String thesistitle = "My thesis title";
    public GradStudent () {
        super("123456789", "Peter");
        System.out.println("This is GradStudent constructor");
    }
}

