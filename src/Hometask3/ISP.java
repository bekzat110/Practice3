package Hometask3;

public class ISP {

    interface Printable {
        void print(String content);
    }

    interface Scannable {
        void scan(String content);
    }

    interface Faxable {
        void fax(String content);
    }

    static class AllInOnePrinter implements Printable, Scannable, Faxable {
        public void print(String content) { System.out.println("Printing: " + content); }
        public void scan(String content)  { System.out.println("Scanning: " + content); }
        public void fax(String content)   { System.out.println("Faxing: " + content); }
    }

    static class BasicPrinter implements Printable {
        public void print(String content) { System.out.println("Printing: " + content); }
    }

    static class PrintScanPrinter implements Printable, Scannable {
        public void print(String content) { System.out.println("Printing: " + content); }
        public void scan(String content)  { System.out.println("Scanning: " + content); }
    }

    public static void main(String[] args) {
        Printable basic = new BasicPrinter();
        basic.print("Hello from BasicPrinter");

        PrintScanPrinter ps = new PrintScanPrinter();
        ps.print("Doc 1");
        ps.scan("Doc 1");

        AllInOnePrinter aio = new AllInOnePrinter();
        aio.print("Doc 2");
        aio.scan("Doc 2");
        aio.fax("Doc 2");
    }
}

