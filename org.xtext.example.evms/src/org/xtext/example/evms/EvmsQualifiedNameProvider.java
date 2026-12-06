package org.xtext.example.evms;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.xtext.naming.QualifiedName;
import org.eclipse.xtext.naming.DefaultDeclarativeQualifiedNameProvider;

public class EvmsQualifiedNameProvider
        extends DefaultDeclarativeQualifiedNameProvider {

    @Override
    public QualifiedName getFullyQualifiedName(EObject object) {

        EStructuralFeature feature =
            object.eClass().getEStructuralFeature("id");

        if (feature != null) {
            Object id = object.eGet(feature);

            return QualifiedName.create(
                String.valueOf(id)
            );
        }

        return super.getFullyQualifiedName(object);
    }
}