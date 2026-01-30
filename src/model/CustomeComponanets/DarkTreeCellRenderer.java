package model.CustomeComponanets;

import hibernate.GroupProduct;
import hibernate.Product;
import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;

public class DarkTreeCellRenderer extends DefaultTreeCellRenderer {
    
    private static final Color DARK_BG = new Color(34, 34, 34);
    private static final Color TEXT_FG = Color.WHITE;
    private static final Color SELECTION_BLUE = new Color(0, 120, 215);
    
    private Icon folderIcon = UIManager.getIcon("Tree.closedIcon");
    
    public DarkTreeCellRenderer() {
        
        setClosedIcon(folderIcon);
        setOpenIcon(folderIcon);
        setLeafIcon(folderIcon);
        
        setBackgroundNonSelectionColor(DARK_BG);
        setTextNonSelectionColor(TEXT_FG);
        
        setBackgroundSelectionColor(SELECTION_BLUE);
        setTextSelectionColor(TEXT_FG);
        
        setBorderSelectionColor(null);
    }
    
    @Override
    public Component getTreeCellRendererComponent(JTree tree, Object value,
            boolean sel, boolean expanded, boolean leaf, int row, boolean hasFocus) {
        
        super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);
        
        if (sel) {
            
            setBackground(SELECTION_BLUE);
            
            setForeground(TEXT_FG);
        } else {
            
            setBackground(DARK_BG);
            
            setForeground(TEXT_FG);
        }
        
        if (value instanceof DefaultMutableTreeNode) {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
            
            Object userObject = node.getUserObject();
            
            if (userObject instanceof GroupProduct) {
                GroupProduct group = (GroupProduct) userObject;
                setText(group.getName());
                
            } else if (userObject instanceof Product) {
                Product p = (Product) userObject;
                setText(p.getName());
            } else if (userObject instanceof String) {
                setText(userObject.toString());
            }
        }
        return this;
    }
    
}
