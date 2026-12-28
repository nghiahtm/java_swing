package org.example.usecase;

import org.example.common.constants.StringConstants;
import org.example.db.PublisherDB;
import org.example.interfaces.IPublisher;
import org.example.models.PublisherModel;

import java.util.List;

public class PublisherUseCase implements IPublisher {
    private final PublisherDB db;

    public PublisherUseCase() {
        db = PublisherDB.getInstance();
    }

    @Override
    public boolean isSuccessAddPublisher(PublisherModel publisher) {
        return db.isAddPublisher(publisher);
    }

    @Override
    public boolean isSuccessEditPublisher(PublisherModel publisher) {
        return db.isUpdatePublisher(publisher);
    }

    @Override
    public String showNotificationRemove(int id) {
        if (db.isExistPublisherInBook(id)) {
            return StringConstants.publisherInUse;
        }
        if (!db.isDeletedPublisher(id)) {
            return StringConstants.connectError;
        }
        return "OK";
    }

    @Override
    public List<PublisherModel> getPublishers(String keyword) {
        return db.getPublishers(keyword);
    }
}
