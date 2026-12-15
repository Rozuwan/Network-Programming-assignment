// Q2
import java.nio.CharBuffer;

public class BufferConceptsDemo {

    public static void main(String[] args) {

        // 1. Filling and Draining Buffer
        System.out.println("=== 1. Filling & Draining Buffer ===");

        CharBuffer buffer = CharBuffer.allocate(12);

        // Filling buffer
        buffer.put('H');
        buffer.put('e');
        buffer.put('l');
        buffer.put('l');
        buffer.put('o');

        // Draining buffer
        buffer.flip();

        StringBuilder drainedText = new StringBuilder();

        while (buffer.hasRemaining()) {
            drainedText.append(buffer.get());
        }

        System.out.println("Drained Content: " + drainedText);


        // 2. Duplicating Buffer
        System.out.println("\n=== 2. Duplicating Buffer ===");

        buffer.rewind();

        CharBuffer duplicateBuf = buffer.duplicate();

        System.out.println("Original Buffer Content: " + buffer);
        System.out.println("Duplicate Buffer Content: " + duplicateBuf);

        // Modifying original buffer
        buffer.put(0, 'J');

        System.out.println("After modifying index 0 to 'J':");
        System.out.println("Duplicate Buffer Content: " + duplicateBuf);


        // 3. Slicing Buffer
        System.out.println("\n=== 3. Slicing Buffer ===");

        buffer.position(1);
        buffer.limit(4);

        CharBuffer sliceBuf = buffer.slice();

        System.out.println("Sliced Buffer Content: " + sliceBuf);
        System.out.println("Slice Capacity: " + sliceBuf.capacity());


        // 4. Compacting Buffer
        System.out.println("\n=== 4. Compacting Buffer ===");

        CharBuffer compBuf = CharBuffer.allocate(12);

        compBuf.put("DataToWrite");

        compBuf.flip();

        // Read first 4 characters
        System.out.print("Read 4 chars: ");

        for (int i = 0; i < 4; i++) {
            System.out.print(compBuf.get());
        }

        System.out.println();

        // Compact remaining unread characters
        compBuf.compact();

        System.out.println(
            "Position after compacting: " + compBuf.position()
        );

        System.out.println(
            "Remaining capacity for new writes: " + compBuf.remaining()
        );
    }
}
