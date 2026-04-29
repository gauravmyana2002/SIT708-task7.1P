package com.example.myapplication;

public class LostFoundItem {
    private final long id;
    private final String type;
    private final String title;
    private final String category;
    private final String description;
    private final String location;
    private final String contact;
    private final String imageUri;
    private final long createdAt;

    public LostFoundItem(long id, String type, String title, String category, String description,
                         String location, String contact, String imageUri, long createdAt) {
        this.id = id;
        this.type = type;
        this.title = title;
        this.category = category;
        this.description = description;
        this.location = location;
        this.contact = contact;
        this.imageUri = imageUri;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public String getContact() {
        return contact;
    }

    public String getImageUri() {
        return imageUri;
    }

    public long getCreatedAt() {
        return createdAt;
    }
}
