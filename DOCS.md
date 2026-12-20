# Documentation
## Table of contents
 - Overview - A high level overview of our design process and prototypes.
 - Design - Detail of the physical design of the robot and rationale of why certain features were included or not.
 - Control system - A technical breakdown of how the code works.

## Overview:
In our 2026-27 robot we focused on building a simple yet reliable design that is easily repairable during a competition. One major change we made from previous years was that we had two prototypes being worked on simultaneously by separate design teams, one was carefully planned out in CAD before any actual work was done, this team was led by Advay Kavathekar. The other was built on-the-fly to improve iteration speed, this team was led by Alan Fine. Both teams kept their code in this repository under different branches, all branches that start with Alan were used by Alan's team and all branches that start with Advay were used by Advay's team. This documentation will focus on the robot we end up taking to the competition and thus is subject to change between competitions if we use the other robot. Enough of that, on to the docs!

## Design:
We decided to reuse many of the same features from last year's design for the sake of simplicity. One of the major features we kept was the drivetrain, while we do realize that a direct drive is not the safest for the motors, it is the simplest and by far the most reliable drive train mechanism. during our brainstorming phase, we debated using a tank drive system instead of Meccanum wheels, but we ultimately decided against it because we valued being able to strafe.

Our launcher is a flywheel launcher that is driven by a 1:1 AndyMark motor through a set of bevel gears, this is what produces our robot's characteristic "reving up" sound. This launcher was a point of debate between the two prototype teams because Advay wanted to use a centrifugal turret launcher and Alan wanted to use a flywheel launcher so our two prototypes have fundamentally different approaches to the launcher.  
