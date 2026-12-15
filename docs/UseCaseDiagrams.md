# Use case diagrams

The fan is the user of the Android app or the companion desktop application. Jolpica F1 participates only when a season is downloaded. The archive is internal to Pitwall.

## Season tasks

![Season use cases](diagrams/UseCases-Season.png)

[Editable PlantUML](diagrams/UseCases-Season.puml)

| Use case | Trigger | Successful outcome | Alternative |
| --- | --- | --- | --- |
| UC01 | Open calendar | Race schedule and next event | Finale appears if no future event remains |
| UC02 | Select driver | Team, nationality, points and performance | Empty list if no matching driver |
| UC03 | Select constructor | Line-up, points and achievements | No table if unavailable |
| UC04 | Toggle standings | Ordered drivers or constructors | Missing standings message |
| UC07 | Select season | Display stored or downloaded data | Preserve prior year after a failed request |
| UC08 | Refresh or choose an uncached older year | Download, merge and cache data | Explain failure and allow another attempt |

## History tasks

![History use cases](diagrams/UseCases-History.png)

[Editable PlantUML](diagrams/UseCases-History.puml)

- **UC05** opens the championship archive. Entering a search is optional. A title count includes the full archive even when the visible list is filtered.
- **UC06** opens a selected race. The app adds the podium and finishing order when results exist. If results are pending the race information stays visible.
