

public class player{
    private String Name;
    private char Symbol;

    public player(String Name, char Symbol){
        SetName(Name);
        SetSymbol(Symbol);
    }

    public void SetName(String name){
        if(!name.isEmpty())
        this.Name = name;
    }

    public void SetSymbol(char symbol){
        if(symbol != '\0'){
            this.Symbol = symbol;
        }
        
    }
    public String GetName(){
        return this.Name;
    }
    public char GetSymbol(){
        return this.Symbol;
    }
}