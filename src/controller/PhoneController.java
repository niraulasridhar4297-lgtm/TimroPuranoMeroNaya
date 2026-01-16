package controller;

import model.Phone;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class PhoneController {

    // Main phone storage
    private ArrayList<Phone> phoneList = new ArrayList<>();

    // Recently added phones (last 5)
    private Queue<Phone> recentPhones = new LinkedList<>();

    // Deleted phones history
    private Stack<Phone> deletedPhones = new Stack<>();

    // ADD PHONE
    public boolean addPhone(Phone phone) {
        // prevent duplicate phoneId
        for (Phone p : phoneList) {
            if (p.getPhoneId().equalsIgnoreCase(phone.getPhoneId())) {
                return false;
            }
        }

        phoneList.add(phone);

        // maintain recent phones queue (max 5)
        recentPhones.add(phone);
        if (recentPhones.size() > 5) {
            recentPhones.poll();
        }

        return true;
    }

    // GET ALL PHONES
    public ArrayList<Phone> getAllPhones() {
        return phoneList;
    }

    // DELETE PHONE
    public boolean deletePhone(String phoneId) {
        for (Phone p : phoneList) {
            if (p.getPhoneId().equalsIgnoreCase(phoneId)) {
                phoneList.remove(p);
                deletedPhones.push(p);
                return true;
            }
        }
        return false;
    }

    // SEARCH BY ID (Linear for now)
    public Phone searchById(String phoneId) {
        for (Phone p : phoneList) {
            if (p.getPhoneId().equalsIgnoreCase(phoneId)) {
                return p;
            }
        }
        return null;
    }

    // RECENT PHONES
    public Queue<Phone> getRecentPhones() {
        return recentPhones;
    }public void loadSampleData() {
    // Clear first (optional safe)
    phoneList.clear();
    recentPhones.clear();
    deletedPhones.clear();

    addPhone(new Phone("P001", "Apple", "iPhone 12", 65000, "Good", 128, 2020, "Sridhar"));
    addPhone(new Phone("P002", "Samsung", "Galaxy S21", 55000, "Good", 256, 2021, "Roshit"));
    addPhone(new Phone("P003", "Xiaomi", "Redmi Note 12", 22000, "Excellent", 128, 2023, "Oscar"));
    addPhone(new Phone("P004", "OnePlus", "9 Pro", 48000, "Fair", 128, 2021, "Aryan"));
    addPhone(new Phone("P005", "Vivo", "V23", 30000, "Good", 128, 2022, "Naitik"));
}
public boolean updatePhone(String phoneId, String brand, String model, double price,
                           String condition, int storageGB, int year, String sellerName) {

    for (Phone p : phoneList) {
        if (p.getPhoneId().equalsIgnoreCase(phoneId)) {
            p.setBrand(brand);
            p.setModel(model);
            p.setPrice(price);
            p.setCondition(condition);
            p.setStorageGB(storageGB);
            p.setYear(year);
            p.setSellerName(sellerName);
            return true;
        }
    }
    return false;
}
// Sort by phoneId (needed before binary search)
public void sortByIdAscending() {
    phoneList.sort((a, b) -> a.getPhoneId().compareToIgnoreCase(b.getPhoneId()));
}

// Binary search by phoneId (after sorting)
public Phone binarySearchById(String phoneId) {
    sortByIdAscending();

    int low = 0;
    int high = phoneList.size() - 1;

    while (low <= high) {
        int mid = (low + high) / 2;
        Phone midPhone = phoneList.get(mid);

        int cmp = midPhone.getPhoneId().compareToIgnoreCase(phoneId);

        if (cmp == 0) return midPhone;
        if (cmp < 0) low = mid + 1;
        else high = mid - 1;
    }
    return null;
}
public void sortByPriceAscending() {
    phoneList.sort((a, b) -> Double.compare(a.getPrice(), b.getPrice()));
}

public void sortByPriceDescending() {
    phoneList.sort((a, b) -> Double.compare(b.getPrice(), a.getPrice()));
}

public void sortByYearAscending() {
    phoneList.sort((a, b) -> Integer.compare(a.getYear(), b.getYear()));
}

public void sortByYearDescending() {
    phoneList.sort((a, b) -> Integer.compare(b.getYear(), a.getYear()));
}
public int countByBrand(String brand) {
    int count = 0;
    for (Phone p : phoneList) {
        if (p.getBrand().equalsIgnoreCase(brand)) {
            count++;
        }
    }
    return count;
}
public Stack<Phone> getDeletedPhones() {
    return deletedPhones;
}
public boolean buyPhone(String phoneId) {
    // when a user buys a phone, it is removed from available list
    return deletePhone(phoneId); // reuse delete logic + stack history
}

}
