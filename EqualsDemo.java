class Students {
    int roll;
    String name;

    Students(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        Students s = (Students) obj;
        return this.roll == s.roll && this.name.equals(s.name);
    }
}

public class EqualsDemo {
    public static void main(String[] args) {
        Students s1 = new Students(1, "Amit");
        Students s2 = new Students(1, "Amit");

        if (s1.equals(s2))
            System.out.println("Students are equal");
        else
            System.out.println("Students are not equal");
    }
}