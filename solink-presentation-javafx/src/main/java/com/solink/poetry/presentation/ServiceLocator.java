package com.solink.poetry.presentation;

import com.solink.poetry.application.usecase.CreatePoem;
import com.solink.poetry.application.usecase.ListPoems;
import com.solink.poetry.application.usecase.UpdatePoem;
import com.solink.poetry.application.usecase.DeletePoem;

public class ServiceLocator {
    private static CreatePoem createPoem;
    private static ListPoems listPoems;
    private static UpdatePoem updatePoem;
    private static DeletePoem deletePoem;

    public static void set(CreatePoem c, ListPoems l, UpdatePoem u, DeletePoem d) {
        createPoem = c;
        listPoems = l;
        updatePoem = u;
        deletePoem = d;
    }

    public static CreatePoem createPoem() { return createPoem; }
    public static ListPoems listPoems() { return listPoems; }
    public static UpdatePoem updatePoem() { return updatePoem; }
    public static DeletePoem deletePoem() { return deletePoem; }
}
