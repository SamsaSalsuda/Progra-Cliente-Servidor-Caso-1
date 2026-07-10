/*
 * AbsoluteLayout - administrador de layout de posiciones absolutas.
 * Incluido en el proyecto para no depender de una librería externa.
 */
package org.netbeans.lib.awtextra;

import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.LayoutManager2;
import java.io.Serializable;
import java.util.Enumeration;
import java.util.Hashtable;

public class AbsoluteLayout implements LayoutManager2, Serializable {

    protected Hashtable<Component, AbsoluteConstraints> constraints = new Hashtable<>();

    @Override
    public void addLayoutComponent(String name, Component comp) {
        throw new IllegalArgumentException();
    }

    @Override
    public void addLayoutComponent(Component comp, Object constr) {
        if (constr instanceof AbsoluteConstraints) {
            constraints.put(comp, (AbsoluteConstraints) constr);
        } else {
            throw new IllegalArgumentException(
                    "Constraint debe ser de tipo AbsoluteConstraints");
        }
    }

    @Override
    public void removeLayoutComponent(Component comp) {
        constraints.remove(comp);
    }

    @Override
    public Dimension minimumLayoutSize(Container parent) {
        return preferredLayoutSize(parent);
    }

    @Override
    public Dimension preferredLayoutSize(Container parent) {
        int maxWidth = 0;
        int maxHeight = 0;

        Enumeration<Component> keys = constraints.keys();
        while (keys.hasMoreElements()) {
            Component comp = keys.nextElement();
            AbsoluteConstraints ac = constraints.get(comp);
            Dimension size = comp.getPreferredSize();

            int width = ac.getWidth();
            if (width == -1) {
                width = size.width;
            }
            int height = ac.getHeight();
            if (height == -1) {
                height = size.height;
            }

            if (ac.x + width > maxWidth) {
                maxWidth = ac.x + width;
            }
            if (ac.y + height > maxHeight) {
                maxHeight = ac.y + height;
            }
        }

        Insets insets = parent.getInsets();
        return new Dimension(
                maxWidth + insets.left + insets.right,
                maxHeight + insets.top + insets.bottom);
    }

    @Override
    public void layoutContainer(Container parent) {
        Insets insets = parent.getInsets();

        for (int i = 0; i < parent.getComponentCount(); i++) {
            Component comp = parent.getComponent(i);
            AbsoluteConstraints ac = constraints.get(comp);
            if (ac != null) {
                Dimension size = comp.getPreferredSize();

                int width = ac.getWidth();
                if (width == -1) {
                    width = size.width;
                }
                int height = ac.getHeight();
                if (height == -1) {
                    height = size.height;
                }

                comp.setBounds(insets.left + ac.x, insets.top + ac.y, width, height);
            }
        }
    }

    @Override
    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    @Override
    public float getLayoutAlignmentX(Container target) {
        return 0.5f;
    }

    @Override
    public float getLayoutAlignmentY(Container target) {
        return 0.5f;
    }

    @Override
    public void invalidateLayout(Container target) {
    }
}
