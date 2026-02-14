package momento.src;

public class Main {
    public static void main(String[] args) {
        Editor editor=new Editor();
        CareTaker careTaker=new CareTaker();

        editor.write("hello");
        careTaker.saveMomento(editor.save());

        editor.write("bye");
        careTaker.saveMomento(editor.save());

        System.out.println(editor.getContent());

        careTaker.undo(editor);

        System.out.println(editor.getContent());


    }
}
