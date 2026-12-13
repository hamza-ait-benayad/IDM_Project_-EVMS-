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

## Generate the SQLite database with Acceleo

1. In Eclipse Modeling Tools with **Acceleo 3** installed, import `EVMS` and `EVMS.acceleo` as existing projects. Build both projects with Java 21.
2. Right-click `EVMS.acceleo/src/EVMS/acceleo/main/generate.mtl` and choose **Run As → Acceleo Application**. You can also create an **Acceleo Application** under **Run Configurations** with `EVMS.acceleo` as the project and `EVMS.acceleo.main.Generate` as the main class.
3. Create a target directory such as `EVMS.acceleo/target/sample_system`. Set **Model** to `EVMS/instances/sample_system.evms` and **Target** to that directory. Click **Run** to generate `evms.sql`. Repeat with `EVMS/instances/conference_ia.evms` and a separate target directory to keep both scripts.
4. Run each script against a new SQLite database. With the SQLite CLI and PowerShell, run the following from the repository root.

   ```powershell
   sqlite3 -bail EVMS.acceleo/target/sample_system/evms.db ".read EVMS.acceleo/target/sample_system/evms.sql"
   sqlite3 EVMS.acceleo/target/sample_system/evms.db "PRAGMA foreign_key_check; SELECT COUNT(*) FROM evenement; SELECT COUNT(*) FROM inscription;"
   ```

   The foreign key check should return no rows. The count queries should return `2` and `4` for `sample_system`, or `1` and `2` for `conference_ia`. Dates are stored as UTC ISO 8601 text. Each script creates the tables and loads one model, so use a fresh database for each import.

## License

No license has been specified yet.
