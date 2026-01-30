
package model.CustomeComponanets;


import javax.swing.JComboBox;

public class ComboBoxSuggestion<E> extends JComboBox<E>{
    
    public ComboBoxSuggestion(){
    
        setUI(new ComboSuggestionUI());
        
    }

    public void setModel(ComboBoxSuggestion<String> model) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
