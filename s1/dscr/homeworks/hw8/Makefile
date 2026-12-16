MAIN = main

.PHONY: all build clean cleanall view

all: build

build:
	latexmk -pdfxe -interaction=nonstopmode -synctex=1 -file-line-error $(MAIN).tex

watch:
	latexmk -pdfxe -interaction=nonstopmode -synctex=1 -file-line-error -pvc $(MAIN).tex

view:
	xdg-open $(MAIN).pdf >/dev/null 2>&1 &

clean:
	latexmk -c $(MAIN).tex

cleanall:
	latexmk -C $(MAIN).tex

