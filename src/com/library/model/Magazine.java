package com.library.model;

public class Magazine extends LibraryItem implements Borrowable {
    private int issueNumber;
    private boolean borrowed;
    private String borrowerName;

    public Magazine(String id, String title, int year, int issueNumber) {
        super(id, title, year);
        setIssueNumber(issueNumber);
    }

    public int getIssueNumber() { return issueNumber; }
    public String getBorrowerName() { return borrowerName; }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be greater than 0.");
        }
        this.issueNumber = issueNumber;
    }

    @Override
    public void borrow(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        borrowed = true;
        borrowerName = name.trim();
    }

    @Override
    public void returnItem() {
        borrowed = false;
        borrowerName = null;
    }

    @Override
    public boolean isBorrowed() { return borrowed; }

    @Override
    public String getDetails() {
        String status = borrowed ? "Borrowed by " + borrowerName : "Available";
        return "Magazine: " + getTitle() + "\nIssue #: " + issueNumber
                + "\nYear: " + getYear() + "\nStatus: " + status;
    }

    @Override
    public String toString() {
        return "Magazine[" + getTitle() + " #" + issueNumber + ", " + getYear() + "]";
    }
}