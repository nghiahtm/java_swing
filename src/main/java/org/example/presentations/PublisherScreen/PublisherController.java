package org.example.presentations.PublisherScreen;

import org.example.models.PublisherModel;
import org.example.usecase.PublisherUseCase;

import java.util.List;

public class PublisherController {
    private final PublisherUseCase useCase;

    public PublisherController() {
        useCase = new PublisherUseCase();
    }

    public List<PublisherModel> getPublishers(String keyword) {
        return useCase.getPublishers(keyword);
    }

    public String removePublisher(int id) {
        return useCase.showNotificationRemove(id);
    }

    public boolean isEditPublisher(PublisherModel publisher) {
        return useCase.isSuccessEditPublisher(publisher);
    }

    public boolean isAddPublisher(PublisherModel publisher) {
        return useCase.isSuccessAddPublisher(publisher);
    }
}
