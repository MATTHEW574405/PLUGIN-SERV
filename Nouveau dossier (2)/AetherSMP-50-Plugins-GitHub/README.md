# ✦ AetherSMP — Suite Complète de 50 Plugins Minecraft (Paper 1.21+)

Serveur **Survie SMP + PvP Compétitif** propulsé par le **Twist Éclipse & Vol d'Âmes**.

## 🌑 Le Twist : Éclipse Solaire & Vol d'Âmes
1. **Éclipse Solaire (`AetherEclipse`)** : Toutes les 2 heures (ou via `/eclipse`), le ciel s'assombrit pendant 15 minutes. Le PvP s'active sur toute la carte et tous les loots/XP sont **doublés**.
2. **Vol d'Âmes (`AetherSouls`)** : Éliminer un joueur en PvP lui retire **1 cœur permanent** et vous en offre **+1** (jusqu'à 20 cœurs). Au maximum, vous obtenez des **Cristaux d'Âme** échangeables.
3. **Reliques, Lunes de Sang & Failles** : Des événements dynamiques (`AetherRelics`, `AetherBloodMoon`, `AetherRifts`) transforment l'exploration et les combats de clans.

## 🚀 Compilation automatique sur GitHub (0 installation requise)
Ce dépôt contient un workflow **GitHub Actions** (`.github/workflows/build.yml`) prêt à l'emploi :
1. Crée un nouveau dépôt sur **GitHub** (ex: `AetherSMP-Plugins`).
2. Envoie tout le contenu de ce dossier sur GitHub (`git init`, `git add .`, `git commit -m "Init 50 plugins"`, `git push`).
3. Va dans l'onglet **Actions** de ton dépôt GitHub → clique sur **Build 50 AetherSMP Plugins**.
4. Télécharge l'artifact **`AetherSMP-50-Plugins-JARs`** contenant les **50 fichiers `.jar`** déjà compilés pour ton dossier `/plugins` !

## 📦 Liste des 50 Plugins inclus
| # | Plugin | Catégorie | Description |
|---|--------|-----------|-------------|
| 1 | `AetherScoreboard` | Core & UI | Scoreboard anime dynamique avec detection anti-cheat/mods et stats en temps reel |
| 2 | `AetherTab` | Core & UI | Tablist animee avec header/footer, grades, ping, TPS et prefixe de clan |
| 3 | `AetherCore` | Core & UI | Commandes essentielles (/spawn, /fly, /heal, /feed, /gamemode, /invsee) |
| 4 | `AetherChat` | Core & UI | Formatage du chat moderne avec hover info, mentions sonores et anti-spam |
| 5 | `AetherRanks` | Core & UI | Systeme de grades et permissions leger (Joueur, VIP, MVP, Mod, Admin) |
| 6 | `AetherJoin` | Core & UI | Messages de connexion/deconnexion personnalises, feux d'artifice et MOTD |
| 7 | `AetherEconomy` | Core & UI | Economie complete (/bal, /pay, /eco) avec sauvegarde YAML et formatage K/M |
| 8 | `AetherHome` | Core & UI | Gestion des residences (/sethome, /home, /delhome) avec delai de teleportation |
| 9 | `AetherTPA` | Core & UI | Systeme de teleportation entre joueurs (/tpa, /tpaccept, /tpdeny) |
| 10 | `AetherWarps` | Core & UI | Points de teleportation publics (/warp, /setwarp, /delwarp) avec menu GUI |
| 11 | `AetherEclipse` | Twist Eclipse | Cycle d'Eclipse Solaire toutes les 2h : mobs mutants, drop x2 et PvP actif partout |
| 12 | `AetherSouls` | Twist Eclipse | Vol d'ames en PvP : tuer un joueur vole 1 coeur permanent (max 20 coeurs) et drop un Cristal d'Ame |
| 13 | `AetherRelics` | Twist Eclipse | 10 Reliques mythiques craftables avec pouvoirs actifs (Dash, Onde de choc, Invisibilite) |
| 14 | `AetherBloodMoon` | Twist Eclipse | Lunes de Sang aleatoires la nuit : zombies rapides, meteores et coffres legendaires |
| 15 | `AetherRifts` | Twist Eclipse | Failles dimensionnelles apparaissant sur la map avec vagues de boss et loot rare |
| 16 | `AetherCurses` | Twist Eclipse | Maledictions PvP : mourir applique une malediction temporaire purifiable a l'autel |
| 17 | `AetherTotems` | Twist Eclipse | Totems de territoire posables donnant regeneration aux allies et lenteur aux ennemis |
| 18 | `AetherBounties` | Twist Eclipse | Primes sur la tete des joueurs (/bounty) automatiquement augmentees en serie de kills |
| 19 | `AetherGravity` | Twist Eclipse | Zones d'apesanteur et bottes anti-gravite dans les biomes hauts |
| 20 | `AetherAltar` | Twist Eclipse | Autel de sacrifice au spawn pour echanger des ames contre des enchantements interdits |
| 21 | `AetherCombatTag` | PvP & Combat | Anti-deconnexion en combat (15s) avec blocage des commandes et mort instantanee si deco |
| 22 | `AetherDuels` | PvP & Combat | Systeme de duels 1v1 en arene (/duel) avec kits personnalises et restauration d'inventaire |
| 23 | `AetherKOTH` | PvP & Combat | King of the Hill automatique : capture de zone pendant 3 minutes pour recompenses |
| 24 | `AetherKillstreaks` | PvP & Combat | Series d'eliminations avec annonces globales, effets de vitesse et primes |
| 25 | `AetherCrystalNerf` | PvP & Combat | Equilibrage du PvP Cristal/Ancre pour garder des combats dynamiques et skill-based |
| 26 | `AetherSoup` | PvP & Combat | Option de soin instantane aux soupes et potions rapides en zone PvP |
| 27 | `AetherKnockback` | PvP & Combat | Ajustement fin du recul (Knockback) et des combos en PvP 1.21 |
| 28 | `AetherHitStats` | PvP & Combat | Indicateur de degats en ActionBar et affichage de la vie restante de l'adversaire |
| 29 | `AetherSafeZone` | PvP & Combat | Barriere visuelle de verre rouge empechant les joueurs en combat d'entrer au spawn |
| 30 | `AetherLootChest` | PvP & Combat | Coffre tombal protege 30s au lieu de mort pour eviter le despawn des items |
| 31 | `AetherClans` | Clans & SMP | Creation de clans (/clan create, /clan invite, /clan home, /clan chat) et guerres |
| 32 | `AetherClaims` | Clans & SMP | Protection de chunks a la pelle en or avec gestion des permissions d'allies |
| 33 | `AetherAuction` | Clans & SMP | Hotel des ventes global en GUI (/ah) pour vendre et acheter entre joueurs |
| 34 | `AetherShop` | Clans & SMP | Boutique serveur complete en interface graphique (/shop) par categories |
| 35 | `AetherJobs` | Clans & SMP | Metiers (Mineur, Chasseur, Bucheron, Fermier) rapportant de l'argent et de l'XP |
| 36 | `AetherSkills` | Clans & SMP | Competences RPG passives (Force, Agilite, Minage, Defense) avec niveaux |
| 37 | `AetherCrates` | Clans & SMP | Caisses mysteres au spawn avec animation roulette et cles gagnables en jeu |
| 38 | `AetherTrade` | Clans & SMP | Echange securise joueur-a-joueur (/trade) en inventaire double avec validation |
| 39 | `AetherQuests` | Clans & SMP | Quetes journalieres et hebdomadaires automatiques avec recompenses |
| 40 | `AetherBank` | Clans & SMP | Banque physique et virtuelle avec interets horaires et protection contre la mort |
| 41 | `AetherAntiCheat` | Securite & QoL | Detection rapide Reach, KillAura, Fly, Speed et analyse de packets/mods |
| 42 | `AetherMod` | Securite & QoL | Outils staff (/vanish, /freeze, /staffchat, /warn, /tempban) |
| 43 | `AetherClearLag` | Securite & QoL | Nettoyage intelligent des entites au sol avec compte a rebours et optimisation TPS |
| 44 | `AetherTreeCapitator` | Securite & QoL | Abattage complet des arbres en cassant la base avec une hache en sneakan |
| 45 | `AetherVeinMiner` | Securite & QoL | Minage de filons entiers de minerais en maintenant Shift |
| 46 | `AetherBackpacks` | Securite & QoL | Sacs a dos portables (/backpack) extensibles jusqu'a 54 slots |
| 47 | `AetherSleep` | Securite & QoL | Passage de la nuit des que 30% des joueurs dorment avec animation acceleree |
| 48 | `AetherSit` | Securite & QoL | Possibilite de s'asseoir sur les escaliers, dalles et tapis (/sit) |
| 49 | `AetherHolograms` | Securite & QoL | Hologrammes flottants configurables (/holo) pour les classements et infos |
| 50 | `AetherBackup` | Securite & QoL | Sauvegarde automatique des donnees joueurs et mondes toutes les 30 minutes |