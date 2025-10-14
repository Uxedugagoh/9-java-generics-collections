package com.example.task02;

import java.io.*;
import java.nio.file.Files;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class SavedList<E extends Serializable> extends AbstractList<E> {
    private final File file;
    private final List<E> list;
    private final Logger logger = Logger.getLogger(SavedList.class.getName());

    public SavedList(File file) throws IOException {
        this.file = file;
        this.list = load();
    }

    private List<E> load() throws IOException {
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(file.toPath()))) {
            return (List<E>) ois.readObject();
        } catch (ClassNotFoundException e) {
            logger.severe("Ошибка при чтении данных из файла: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private void save() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(file.toPath()))) {
            oos.writeObject(list);
        } catch (IOException e) {
            logger.severe("Не удалось сохранить список в файл '" + file.getName() + "': " + e.getMessage());
        }
    }

    @Override
    public E get(int index) {
        return list.get(index);
    }

    @Override
    public E set(int index, E element) {
        E prev = list.set(index, element);
        try {
            save();
        } catch (IOException e) {
            logger.warning("Ошибка при сохранении после изменения элемента по индексу " + index + ": " + e.getMessage());
        }
        return prev;
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public void add(int index, E element) {
        list.add(index, element);
        try {
            save();
        } catch (IOException e) {
            logger.warning("Ошибка при сохранении после добавления элемента: " + e.getMessage());
        }
    }

    @Override
    public E remove(int index) {
        E removed = list.remove(index);
        try {
            save();
        } catch (IOException e) {
            logger.warning("Ошибка при сохранении после удаления элемента: " + e.getMessage());
        }
        return removed;
    }
}
