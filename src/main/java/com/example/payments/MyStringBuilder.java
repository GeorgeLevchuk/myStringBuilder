package com.example.payments;

import java.util.ArrayDeque;
import java.util.Deque;

public class MyStringBuilder { //Originator\Создатель при использовании патерна Memento
    private StringBuilder value; //наше внутренее изменяемое состояние

    private final Deque<Snapshot> history = new ArrayDeque<>(); //история состояний
    //Caretaker\Смотритель при использовании патерна Memento
    // Deque подходит для реализация undo() чтобы процедура была пошаговой.

    public MyStringBuilder() {
        this.value = new StringBuilder();
    }

    public MyStringBuilder(String initialValue) {
        this.value = new StringBuilder(initialValue);
    }

 //    То есть перед каждой изменяющей операцией:
//    1. сделать snapshot текущего состояния
//    2. положить snapshot в history
//    3. изменить строку

    // -------------------------
    // Изменяющие методы
    // -------------------------

    public MyStringBuilder append(String str){
        saveSnapshot();
        value.append(str);
        return this;
    }

    public MyStringBuilder append(char c){
        saveSnapshot();
        value.append(c);
        return this;
    }

    public MyStringBuilder delete(int start, int end){
        saveSnapshot();
        value.delete(start,end);
        return this;
    }

//    При undo():
//    1. достать последний snapshot
//    2. восстановить состояние

    //undo() - Восстанавливает состояние из снимка
    public MyStringBuilder undo(){
        if(!history.isEmpty()){
            Snapshot snapshot = history.pop();
            restore(snapshot);
        }
        return this;
    }

    private void saveSnapshot() {
        history.push(createSnapshot());
    }

    private Snapshot createSnapshot() {
        return new Snapshot(value.toString());
    }

    private void restore(Snapshot snapshot) {
        value = new StringBuilder(snapshot.value);
    }

    @Override
    public String toString() {
        return value.toString();
    }

    // =========================
    // Snapshot
    // =========================

    private static final class Snapshot {//Memento

        private final String value ;

        private Snapshot(String value) {
            this.value = value;
        }
    }

}
