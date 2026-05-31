package Thread; // Menyatakan bahwa file ini berada di dalam package Thread

// 1. Definisikan class Thread untuk mencetak nama (tanpa kata kunci public)
class PrintNameThread extends Thread {
    
    PrintNameThread(String name) {
        super(name); // Memanggil constructor class Thread untuk memberi nama thread
        start();     // Menjalankan thread
    }
    
    @Override
    public void run() {
        String name = getName();
        // Melakukan loop sebanyak 50 kali untuk mencetak nama thread
        for (int i = 0; i < 50; i++) {
            System.out.print(name);
        }
    }
}

// 2. Class utama wajib bernama CobaThread agar sama dengan nama filenya
public class CobaThread {
    public static void main(String[] args) {
        // Menciptakan 4 objek thread yang akan dieksekusi secara bersamaan (multitasking)
        new PrintNameThread("A");
        new PrintNameThread("B");
        new PrintNameThread("C");
        new PrintNameThread("D");
    }
}