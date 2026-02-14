package momento.src;

import java.util.Stack;

public class CareTaker {
    private final Stack<EditorMomento> history=new Stack<>();
    public void saveMomento(EditorMomento momento){
        history.push(momento);
    }

    public void undo(Editor editor){
        if(!history.empty()){
            history.pop();
            editor.restore(history.peek());
        }
    }
}
