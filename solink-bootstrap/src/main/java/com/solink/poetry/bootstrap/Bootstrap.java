package com.solink.poetry.bootstrap;

import com.solink.poetry.application.usecase.CreatePoem;
import com.solink.poetry.application.usecase.ListPoems;
import com.solink.poetry.application.usecase.UpdatePoem;
import com.solink.poetry.application.usecase.DeletePoem;
import com.solink.poetry.infrastructure.repo.FilePoemRepository;
import com.solink.poetry.presentation.MainApp;
import com.solink.poetry.presentation.ServiceLocator;
import javafx.application.Application;
import java.nio.file.Path;

public class Bootstrap {
    public static void main(String[] args) {
        Path storage = Path.of(System.getProperty("user.home"), ".solink", "poems.json");
        var repo = new FilePoemRepository(storage);
        var create = new CreatePoem(repo);
        var list = new ListPoems(repo);
        var update = new UpdatePoem(repo);
        var delete = new DeletePoem(repo);
        ServiceLocator.set(create, list, update, delete);
        Application.launch(MainApp.class, args);
    }
}
