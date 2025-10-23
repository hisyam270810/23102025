public class DaftarNamaPelajaran {
    public static void main(String[] args) {
        String pelajaran[] = {"Matematika", "Bahasa Indonesia", "Bahasa Inggris", "Fisika", "Kimia", "Biologi", "Sejarah", "Geografi"};

        System.out.println("Daftar Nama Pelajaran di Sekolah:");
        for (int i = 0; i < pelajaran.length; i++) {
            System.out.println(i+1+"."+pelajaran[i]);
        }
    }
}
