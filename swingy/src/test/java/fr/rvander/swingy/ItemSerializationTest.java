package fr.rvander.swingy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

import org.junit.jupiter.api.Test;

import fr.rvander.swingy.models.Item;

public class ItemSerializationTest {
    @Test
    void serializer() throws IOException {
        Item item = new Item.Builder()
            .build();
        ByteArrayOutputStream arrayOut = new ByteArrayOutputStream();
        ObjectOutputStream objOut = null;
        objOut = new ObjectOutputStream(arrayOut);
        objOut.writeObject(item);
        byte[] array = arrayOut.toByteArray();
        for (byte b: array) {
            System.out.print(b);
            System.out.print(" ");
        }
        System.out.println();
        System.out.println(array.length);
    }
}
