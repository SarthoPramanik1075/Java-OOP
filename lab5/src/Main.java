
interface Output {
    void outputContent(String message);
}


abstract class OutputDevice implements Output {
    protected String contentBuffer;
    protected int maxWidth;

    protected boolean isValidContentLength() {
        if(maxWidth >= contentBuffer.length())
            return true;
        else
            return false;
    }
}


class Monitor extends OutputDevice {
    public Monitor(int maxWidth) {
        this.maxWidth = maxWidth;
    }

    @Override
    public void outputContent(String message) {
        this.contentBuffer = message;
        if (isValidContentLength()) {
            System.out.println("Monitor Output: " + message);
        } else {
            System.out.println("Content too long for Monitor");
        }
    }
}


class Printer extends OutputDevice {
    public Printer(int maxWidth) {
        this.maxWidth = maxWidth;
    }

    @Override
    public void outputContent(String message) {
        this.contentBuffer = message;
        if (isValidContentLength()) {
            System.out.println("Printer Output: " + message);
        } else {
            System.out.println("Content too long for Printer");
        }
    }
}


class Computer {
    private String message;

    public Computer(String content) {
        this.message = content;
    }

    public void output(OutputDevice device) {
        device.outputContent(message);
    }
}


public class Main {
    public static void main(String[] args) {
        Computer c = new Computer("Hello World");

        Monitor monitor = new Monitor(10);
        Printer printer = new Printer(12);

        c.output(monitor);
        c.output(printer);
    }
}