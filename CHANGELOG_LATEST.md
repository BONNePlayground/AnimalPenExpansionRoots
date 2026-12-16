# Version 1.1

Update to Animal Pens 2.6.0 and Roots 4.0.0.33-alpha. Requires Animal Pens 2.6.0.

- Every animal shows what it drops when attacked, or that it is protected.
- Each interaction is in its own file (`animal_interactions/<entity>/<interaction>.json`), so datapacks can override a single interaction.
- Removed duck and deer ambient sounds, as Roots no longer has them.
- Owls stand on the aviary floor instead of flying in the middle.
- Added a dev-only `/roots_debug build|clear` command that places every Roots animal in its pen or aviary. It is not included in the released jar.
