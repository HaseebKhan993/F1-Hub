# Activity diagrams

## AD01 · Select or refresh a season

UC07 and UC08 share a single route for displaying season data. Failure returns the fan to the previous data.

![Season selection and refresh](diagrams/Activity-Season.png)

[Editable PlantUML](diagrams/Activity-Season.puml)

## AD02 · Find a race

UC01 and UC06 connect the calendar to a race. The results view also accepts a direct search. A missing race and a race without results are different states.

![Grand Prix search and finishing order](diagrams/Activity-Race.png)

[Editable PlantUML](diagrams/Activity-Race.puml)

## AD03 · Read driver and constructor profiles

UC02 and UC03 share search and selection. Each calculates podiums for a different entity.

![Driver and constructor profile activity](diagrams/Activity-Profiles.png)

[Editable PlantUML](diagrams/Activity-Profiles.puml)
