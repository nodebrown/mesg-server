package com.lacosec.mesg.services;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@Service
public class DataService {

    @Autowired
    private Firestore firestore;

    public DocumentSnapshot get(String collection, String id) {
        try {
            return firestore.collection(collection).document(id).get().get();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void set(String collection, String key, Object value) {
        try {
            WriteResult res = firestore.collection(collection)
                    .document(key)
                    .set(value)
                    .get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete(String collection, String key) {
        firestore.collection(collection).document(key).delete();
    }

    public List<DocumentSnapshot> search(String collection, String key, String value) {
        try {
            return firestore.collection(collection)
                    .whereEqualTo(key, value)
                    .get()
                    .get()
                    .getDocuments()
                    .stream()
                    .collect(Collectors.toUnmodifiableList());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }


    public List<DocumentSnapshot> search(String collection, String key, Object value, String key2, Object value2) {
        try {
            return firestore.collection(collection)
                    .whereEqualTo(key, value)
                    .whereEqualTo(key2, value2)
                    .get()
                    .get()
                    .getDocuments()
                    .stream()
                    .collect(Collectors.toUnmodifiableList());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
