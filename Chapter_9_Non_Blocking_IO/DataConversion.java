// Q3
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

public class DataConversion {

    public static void main(String[] args) {

        int capacity = 8;

        try {

            ByteBuffer bb = ByteBuffer.allocate(capacity);

            // Writing integers using IntBuffer view
            bb.asIntBuffer().put(10).put(20);

            System.out.println("Original ByteBuffer reading integers:");

            for (int i = 0; i < capacity / 4; i++) {
                System.out.println(bb.getInt());
            }

            // Reset position
            bb.rewind();

            int value = bb.getInt();

            System.out.println("\nByte Value 1: " + value);

            int value1 = bb.getInt();

            System.out.println("Next Byte Value 2: " + value1);

            // Attempting to read beyond capacity
            int value2 = bb.getInt();

            System.out.println("Next Byte Value 3: " + value2);

        }
        catch (BufferUnderflowException ex) {

            System.out.println(
                "\nThere are fewer than four bytes remaining in this buffer."
            );

            System.out.println("Exception thrown: " + ex);

        }
    }
}
