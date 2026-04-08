package com.Library.Services;

import com.Library.bean.Item;

public interface LibraryOperation {
    void addNewItem(Item item);
    void displayAllItem();
    void removeItem(int id);
    Item searchItem(int id);
}