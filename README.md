# EVMS — Eclipse Modeling Project

EVMS is an [Eclipse Modeling Framework (EMF)](https://www.eclipse.org/modeling/emf/) project built with
[Ecore](https://www.eclipse.org/modeling/emf/) and [Sirius](https://www.eclipse.org/sirius/).
It defines a metamodel (`eVMS.ecore`), a generator model (`eVMS.genmodel`) and a Sirius
graphical representation (`eVMS.aird`) used to model and visualize the system.

## Project structure

```
.
├── EVMS/
│   ├── .project              # Eclipse project description (Sirius, Java, PDE natures)
│   ├── .classpath            # Java 21 classpath
│   ├── META-INF/
│   │   └── MANIFEST.MF       # OSGi bundle manifest (EVMS 0.1.0)
│   ├── model/
│   │   ├── eVMS.ecore        # Ecore metamodel (EPackage: eVMS)
│   │   ├── eVMS.genmodel     # EMF generator model
│   │   └── eVMS.aird         # Sirius modeling project / diagram
│   └── src/                  # Java sources
├── .metadata/                # Eclipse workspace metadata (not tracked)
└── .gitignore
```

## Requirements

- Eclipse IDE for Modeling Tools (or an Eclipse installation with EMF and Sirius)
- Java 21
- Plug-ins: `org.eclipse.emf.ecore`, `org.eclipse.core.runtime`, `org.eclipse.sirius`,
  `org.eclipse.emf.ecoretools.design`

## Getting started

1. Clone the repository.
2. In Eclipse, choose **File → Import → General → Existing Projects into Workspace**.
3. Select the `EVMS` folder and finish the import.
4. Open `EVMS/model/eVMS.aird` to view the model diagram, or `EVMS/model/eVMS.ecore`
   to edit the metamodel with the Ecore editor.

## Regenerating model code

Right-click `EVMS/model/eVMS.genmodel` → **Generate Model Code** (or **Generate All**).
Generated sources are written to `src-gen/` (ignored by Git) and are rebuilt by the Eclipse builder.

## Notes

- The Eclipse workspace directory (`.metadata/`) and build output (`bin/`) are ignored by Git.
- Model files (`.ecore`, `.genmodel`, `.aird`) are the source of truth and are tracked.

## License

No license has been specified yet.
