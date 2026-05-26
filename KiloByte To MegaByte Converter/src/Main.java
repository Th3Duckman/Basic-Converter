public class Main {
    public static void main(String[] args) {
        double kiloBytes = 120000;
        boolean Result = true;
        {
            if (kiloBytes <= 0d) {
                System.out.println(-1);
            }
            else if (kiloBytes > 0d)
            {
                System.out.println((int) kiloBytes);
            }
        }

        int printConversion;

        double megaBytes;

        if (kiloBytes <= 0) {
            System.out.println("Invalid Value");
        }

        else if (kiloBytes > 0) {
            megaBytes = kiloBytes /  1024;
            int remainderBytes = (int) kiloBytes % 1024;
            System.out.println("MegaBytes: " + (int)megaBytes + " and Bytes " + remainderBytes +  " Bytes: " + (int)kiloBytes);
        }

    }
}