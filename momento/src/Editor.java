package momento.src;

public class Editor {

    private String content;

    public void write(String content){
        this.content=content;
    }

    public EditorMomento save(){
        return new EditorMomento(content);
    }

    public void restore(EditorMomento momento){
        content=momento.getContent();
    }

    public String getContent(){
        return content;
    }
}
