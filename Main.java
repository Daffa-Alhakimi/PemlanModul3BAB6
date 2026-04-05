public class Main {

    public static void main(String[] args) {

        System.out.println("=== MANUSIA ===");
        System.out.println(new Manusia("A", "111", true, true));
        System.out.println();
        System.out.println(new Manusia("B", "112", false, true));
        System.out.println();
        System.out.println(new Manusia("C", "113", true, false));

        System.out.println("\n=== MAHASISWA ===");
        System.out.println(new MahasiswaFILKOM("165150300111100", 2.9, "D", "114", true, false));
        System.out.println();
        System.out.println(new MahasiswaFILKOM("165150300111100", 3.2, "E", "115", true, false));
        System.out.println();
        System.out.println(new MahasiswaFILKOM("165150300111100", 3.8, "F", "116", true, false));

        System.out.println("\n=== PEKERJA ===");
        System.out.println(new Pekerja(1000, 2022, 1, 1, 2, "G", "117", true, true));
        System.out.println();
        System.out.println(new Pekerja(1000, 2015, 1, 1, 0, "H", "118", true, true));
        System.out.println();
        System.out.println(new Pekerja(1000, 2000, 1, 1, 10, "I", "119", true, true));

        System.out.println("\n=== MANAGER ===");
        System.out.println(new Manager("HRD", 7500, 2010, 1, 1, 2, "J", "120", true, true));
    }
}