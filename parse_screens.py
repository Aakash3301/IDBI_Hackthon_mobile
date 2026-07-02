import json
import re
from html.parser import HTMLParser

class SimpleHTMLParser(HTMLParser):
    def __init__(self):
        super().__init__()
        self.headings = []
        self.buttons = []
        self.paragraphs = []
        self.current_tag = None
        self.current_data = []

    def handle_starttag(self, tag, attrs):
        self.current_tag = tag
        self.current_data = []

    def handle_endtag(self, tag):
        data_str = " ".join(self.current_data).strip()
        if data_str:
            if tag in ["h1", "h2", "h3", "h4", "h5", "h6"]:
                self.headings.append(data_str)
            elif tag in ["button", "a"]:
                self.buttons.append(data_str)
            elif tag == "p":
                self.paragraphs.append(data_str)
        self.current_tag = None

    def handle_data(self, data):
        if self.current_tag:
            self.current_data.append(data.strip())

with open("screens.json") as f:
    data = json.load(f)

screens = data["result"]["structuredContent"]["screens"]

output_md = []
output_md.append("# Project Screens Review: FinPulse AI Financial Health Assistant")
output_md.append("\nThis artifact contains a detailed review of all 10 screens in the **FinPulse AI Financial Health Assistant** project (ID: `13118838110787856274`).\n")

output_md.append("## Screen Directory\n")
output_md.append("| Title | Device Type | Resolution | Resource Name |")
output_md.append("| :--- | :--- | :--- | :--- |")

for s in screens:
    title = s.get("title", "Untitled")
    device = s.get("deviceType", "UNSPECIFIED")
    w = s.get("width", 0)
    h = s.get("height", 0)
    name = s.get("name", "")
    output_md.append(f"| **{title}** | {device} | {w}x{h} | `{name}` |")

output_md.append("\n---\n")
output_md.append("## Detailed Screen Analysis\n")

for idx, s in enumerate(screens, 1):
    title = s.get("title", "Untitled")
    device = s.get("deviceType", "UNSPECIFIED")
    w = s.get("width", 0)
    h = s.get("height", 0)
    name = s.get("name", "")
    html = s.get("htmlCode", "")
    
    output_md.append(f"### {idx}. {title}")
    output_md.append(f"- **Resource Name:** `{name}`")
    output_md.append(f"- **Device Type:** {device}")
    output_md.append(f"- **Resolution:** {w}x{h}")
    
    parser = SimpleHTMLParser()
    try:
        parser.feed(html)
    except Exception:
        pass
    
    # Filter and clean lists
    headings = [h for h in parser.headings if h]
    if headings:
        output_md.append("\n**Key Headings:**")
        seen_headings = set()
        for heading in headings[:8]:
            if heading not in seen_headings:
                seen_headings.add(heading)
                output_md.append(f"  - {heading}")
            
    buttons = [b for b in parser.buttons if b]
    seen_buttons = set()
    unique_buttons = []
    for btn in buttons:
        cleaned = btn.replace("\n", " ").strip()
        # limit size of button labels to avoid massive text blocks
        if cleaned and len(cleaned) < 50 and cleaned not in seen_buttons:
            seen_buttons.add(cleaned)
            unique_buttons.append(cleaned)
            
    if unique_buttons:
        output_md.append("\n**Interactive Elements (Buttons/Links):**")
        for btn in unique_buttons[:8]:
            output_md.append(f"  - `[ {btn} ]`")
            
    paragraphs = [p for p in parser.paragraphs if p]
    if paragraphs:
        output_md.append("\n**Content Snippets:**")
        seen_p = set()
        for p in paragraphs[:3]:
            if p not in seen_p and len(p) < 300:
                seen_p.add(p)
                output_md.append(f"  > {p}")
            
    output_md.append("\n---\n")

with open("/Users/aakashkumar/.gemini/antigravity/brain/24c839fa-8123-42c2-a62a-d68383278e14/project_screens_review.md", "w") as f_out:
    f_out.write("\n".join(output_md))
print("Successfully generated detailed review artifact.")
