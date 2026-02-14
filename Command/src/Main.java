interface Command{
    void execute();

}

class BoldCommand implements Command{

    private TextEditor editor;
    BoldCommand(TextEditor editor){
        this.editor=editor;
    }


    @Override
    public void execute() {
        editor.Bold();
    }
}

class ItalisizeCommand implements Command{

    private TextEditor editor;
    ItalisizeCommand(TextEditor editor){
        this.editor=editor;
    }
    @Override
    public void execute() {
        editor.italisize();
    }
}

class Button {
    private Command command;

    public void setCommand(Command command){
        this.command=command;
    }
    public void click(){
        command.execute();
    }
}


class TextEditor{
    public void Bold(){
        System.out.println("Bolding...");
    }
    public void italisize(){
        System.out.println("Intalisizing...");
    }
}

public class Main {
    public static void main(String[] args) {
        TextEditor editor1=new TextEditor();
        TextEditor editor2=new TextEditor();

        Button btn=new Button();
        btn.setCommand(new BoldCommand(editor1));
//        btn.setCommand(new ItalisizeCommand(editor2));

        btn.click();



    }
}