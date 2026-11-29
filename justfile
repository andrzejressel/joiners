set windows-shell := ["pwsh.exe", "-c"]

# Rune few times - sometimes second format is required after the first one changes some files
fmt:
    ./mill "mill.scalalib.scalafmt/" + "__.fix"
    ./mill "mill.scalalib.scalafmt/" + "__.fix"
    ./mill "mill.scalalib.scalafmt/" + "__.fix"

test:
    ./mill __.test

test-watch:
    ./mill -w __.test

intellij:
    ./mill mill.idea/

compile:
    ./mill __.compile

compile-ci $CI="1":
    ./mill __.compile

generate-scaladoc:
    ./mill __.scalaDocGenerated + joiners.javadocGenerated

generate-scaladoc-ci $CI="1":
    ./mill __.scalaDocGenerated + joiners.javadocGenerated

generate-scaladoc-watch:
    ./mill -w __.scalaDocGenerated + joiners.javadocGenerated

code-coverage:
    ./mill scoverage.xmlReportAll + jacocoUnit.jacocoReportFull

publish-local:
    ./mill __.publishLocal

publish:
    ./mill mill.javalib.SonatypeCentralPublishModule/

docs-serve:
    uv run zensical serve

docs-build:
    uv run zensical build

update-version NEW_VERSION:
    git grep -rl "0.0.0-DEV" | grep -v "justfile" | xargs sed -i 's/0.0.0-DEV/{{NEW_VERSION}}/g'
