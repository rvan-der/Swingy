package fr.rvander.swingy.models;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class ItemSerializer {
    public static byte[] toByteArray(Item item) {
        if (item == null) {
            return null;
        }
        ByteArrayOutputStream arrayOut = new ByteArrayOutputStream();
        ObjectOutputStream objOut = null;
        try {
            objOut = new ObjectOutputStream(arrayOut);
            objOut.writeObject(item);
        } catch (IOException e) {
            return null;
        }
        return arrayOut.toByteArray();
    }
}
