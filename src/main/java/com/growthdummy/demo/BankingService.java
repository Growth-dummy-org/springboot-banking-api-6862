package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BankingService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Banking> items = new ArrayList<>();
    private long seq = 0;

    public List<Banking> findAll() {
        return items;
    }

    public Banking create(String name) {
        Banking item = new Banking(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Banking item) {
        System.out.println("created banking " + item.getId());
    }
}
