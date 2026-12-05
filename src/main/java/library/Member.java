
package library;

import java.util.ArrayList;
import java.util.List;

public class Member {

    // Fields
    private String memberId;
    private String name;
    private int maxAllowed;
    private List<LibraryItem> borrowedItems;

    // Constructor
    public Member(String memberId, String name, int maxAllowed) {
        this.memberId = memberId;
        setName(name);
        setMaxAllowed(maxAllowed);
        this.borrowedItems = new ArrayList<>();
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems() {
        return borrowedItems;
    }

    // Setters
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public void setMaxAllowed(int maxAllowed) {
        if (maxAllowed <= 0) {
            throw new IllegalArgumentException("Max allowed must be positive");
        }
        this.maxAllowed = maxAllowed;
    }

    // Borrowing Methods
    public int getBorrowedCount() {
        return borrowedItems.size();
    }

    public boolean canBorrowMore() {
        return borrowedItems.size() < maxAllowed;
    }

    // Helper Methods
    public void addBorrowedItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    public void removeBorrowedItem(LibraryItem item) {
        borrowedItems.remove(item);
    }
}
