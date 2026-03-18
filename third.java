public class third {
    public static void main(String[] args) {

        // Line 1
        System.out.println(String.join("   ",
                String.join(" ", "O", "O", "O"),
                String.join(" ", "O", "O", "O"),
                String.join(" ", "P", "P", "P"),
                String.join(" ", "S", "S", "S")
        ));

        // Line 2
        System.out.println(String.join("   ",
                String.join(" ", "O", " ", "O"),
                String.join(" ", "O", " ", "O"),
                String.join(" ", "P", " ", "P"),
                "S"
        ));

        // Line 3
        System.out.println(String.join("   ",
                String.join(" ", "O", " ", "O"),
                String.join(" ", "O", " ", "O"),
                String.join(" ", "P", "P", "P"),
                String.join(" ", "S", "S", "S")
        ));

        // Line 4
        System.out.println(String.join("   ",
                String.join(" ", "O", " ", "O"),
                String.join(" ", "O", " ", "O"),
                "P",
                String.join(" ", "S", " ", "S")
        ));

        // Line 5
        System.out.println(String.join("   ",
                String.join(" ", "O", "O", "O"),
                String.join(" ", "O", "O", "O"),
                "P",
                String.join(" ", "S", "S", "S")
        ));
    }
}