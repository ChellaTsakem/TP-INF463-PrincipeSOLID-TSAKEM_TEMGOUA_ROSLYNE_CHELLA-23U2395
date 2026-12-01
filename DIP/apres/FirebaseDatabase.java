package dip.apres;

public class FirebaseDatabase implements Database{
    @Override
    public void save(String data) {
        System.out.println("Saving to Firebase: " + data);
    }
}
