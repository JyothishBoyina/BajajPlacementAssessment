from PyPDF2 import PdfReader
from pathlib import Path

paths = [
    Path(r"c:\Users\JYOTHISH BOYINA\Downloads\demo (1)\demo\SQL Qwestion  2 JAVA.pdf"),
    Path(r"c:\Users\JYOTHISH BOYINA\Downloads\demo (1)\demo\VIT_test (1).pdf"),
]

out_dir = Path(__file__).parent.parent / "docs"
out_dir.mkdir(parents=True, exist_ok=True)

for p in paths:
    print(f"--- Reading: {p} ---")
    if not p.exists():
        print(f"File not found: {p}\n")
        continue
    reader = PdfReader(str(p))
    text = []
    for i, page in enumerate(reader.pages, start=1):
        t = page.extract_text()
        if t:
            text.append(t)
        else:
            text.append(f"[page {i} has no extractable text]")
    content = "\n\n".join(text)
    out_file = out_dir / (p.stem + ".txt")
    out_file.write_text(content, encoding="utf-8")
    print(f"Wrote extracted text to: {out_file}")
    print(content[:800])
    print("\n\n")

print("Extraction complete.")
