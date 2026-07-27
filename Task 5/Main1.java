
// 1. Interfaces
interface Printer {
    void printDocument();
}

interface Scanner {
    void scanDocument();
}

interface FaxMachine {
    void faxDocument();
}

// 2. MultiFunctionCopier Class
class MultiFunctionCopier implements Printer, Scanner, FaxMachine {
    @Override
    public void printDocument() {
        System.out.println("Printing from MultiFunctionCopier...");
    }

    @Override
    public void scanDocument() {
        System.out.println("Scanning from MultiFunctionCopier...");
    }

    @Override
    public void faxDocument() {
        System.out.println("Faxing from MultiFunctionCopier...");
    }
}

// 3. BasicPrinter Class
class BasicPrinter implements Printer {
    @Override
    public void printDocument() {
        System.out.println("Printing from BasicPrinter...");
    }
}


public class Main {
    public static void main(String[] args) {
        BasicPrinter basicPrinter = new BasicPrinter();
        basicPrinter.printDocument();

        MultiFunctionCopier mfp = new MultiFunctionCopier();
        mfp.printDocument();
        mfp.scanDocument();
        mfp.faxDocument();
    }
}
