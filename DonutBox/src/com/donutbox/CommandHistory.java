package com.donutbox;

import java.util.Stack;

public class CommandHistory {

    private Stack<Command> done = new Stack<>();

    public void run(Command command) {
        command.execute();
        done.push(command);
    }

    public boolean undoLast() {
        if (done.isEmpty()) {
            return false;
        }
        done.pop().undo();
        return true;
    }
}
