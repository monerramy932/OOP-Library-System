
package library;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {

    // Fields
    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    // Constructor
    public Library() {
        catalog = new HashMap<>();
        members = new HashMap<>();
        borrowedIds = new HashSet<>();
    }

    // Add Item
    public void addItem(LibraryItem item) {
        catalog.put(item.getId(), item);
    }

    // Add Member
    public void addMember(Member m) {
        members.put(m.getMemberId(), m);
    }

    // Borrow Item
    public void borrowItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member does not exist");
        }

        if (item == null) {
            throw new LibraryException("Item does not exist");
        }

        if (item.isBorrowed()) {
            throw new LibraryException("Item is already borrowed");
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException("Member reached borrowing limit");
        }

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);

        System.out.println("Borrowed " + itemId + " to " + memberId + ".");
    }

    // Return Item
    public void returnItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member does not exist");
        }

        if (item == null) {
            throw new LibraryException("Item does not exist");
        }

        if (!member.getBorrowedItems().contains(item)) {
            throw new LibraryException("Member does not have this item");
        }

        item.markReturned();
        member.removeBorrowedItem(item);
        borrowedIds.remove(itemId);

        System.out.println("Returned " + itemId + " from " + memberId + ".");
    }

    // List Catalog
    public void listCatalog() {
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    // Print Report
    public void printReport() {

        Map<String, Integer> itemsByType = new HashMap<>();

        for (LibraryItem item : catalog.values()) {
            String type = item.getType();

            itemsByType.put(
                    type,
                    itemsByType.getOrDefault(type, 0) + 1
            );
        }

        System.out.println("---------- REPORT ----------");
        System.out.println("Total items     : " + catalog.size());
        System.out.println("Currently out   : " + borrowedIds.size());
        System.out.println("Borrowed ids    : " + borrowedIds);
        System.out.println("Items by type   : " + itemsByType);
        System.out.println("Total created   : " +
                LibraryItem.getTotalItemsCreated());
        System.out.println("----------------------------");
    }
}

