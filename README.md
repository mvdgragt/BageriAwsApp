# Grunderna i Cloud Computing

## Introduktion & grundläggande koncept


## Kursbeskrivning: syfte och koppling till

## yrkesrollen

Kursen syftar till att ge en jämförande överblick över de
tjänster som erbjuds på de dominerande
molnplattformarna, med särskilt fokus på och
introduktion till AWS. Med denna kurs får den
studerande grundläggande kunskaper och färdigheter
som är relevanta för den framtida yrkesrollen som
cloudutvecklare, inklusive att skapa och hantera virtuell
infrastruktur, konfigurera infrastrukturfunktioner och
använda serverlös teknik.


## Innehåll och syfte

Kursen syftar till att ge en jämförande överblick över de
tjänster som erbjuds på de dominerande
molnplattformarna, med särskilt fokus på och
introduktion till AWS. De studerande skall få kunskaper
om vad en virtuell infrastruktur och utvecklingsmiljö
innebär, och hur olika tjänster kan användas för Cloud
Computing och utveckling.


## Kursmål

Efter genomförd kurs skall den studerande ha
kunskaper och färdigheter om/i

```
AWS, Azure och GCP
IaaS, PaaS och SaaS
Management console
Amazon EC
Virtuella webb- och applikationsservrar
Infrastrukturfunktioner från "the command line"
Terraform
Ansible
Serverless computing, Lambda.^4
```

## Referenslitteratur

```
AWS Dokumentation: https://docs.aws.amazon.com/
AWS Tutorial:
https://www.simplilearn.com/tutorials/aws-tutorial
AWS Terminologi:
https://distansakademin.github.io/artiklar/aws-
terminologi.html
```

## Om tentamen

```
Skriftlig tentamen
OBS PÅ PLATS
Antingen Kista Stockholm
Alternativt Pusterviksgatan Göteborg
Frågor om
molntjänster AWS EC
Terraform Ansible Serverless computing
Lambda IaaS PaaS
SaaS Management console Virtuella servrar
```

## Självstudier

```
Självstudier är en viktig del av kursen. Det är viktigt att
du som student lägger ner tid på att förstå
kursmaterialet och att göra de övningar som finns i
kursmaterialet.
Varje vecka kommer ni att få en lista med självstudier
som ni ska göra under veckan.
På lektionerna kommer vi att gå igenom det som ni har
läst om och övat på under veckan.
```

# Kursmoment


## AWS, Azure och GCP

```
AWS: Amazon Web Services, världens största
molntjänstleverantör med en marknadsandel på över
30%.
Azure: Microsofts molntjänstplattform, som är den
näst största på marknaden.
GCP: Google Cloud Platform, som är den tredje största
molntjänstplattformen.
Läs mer här:
https://www.digitalocean.com/resources/article/compa
ring-aws-azure-gcp
```

**Tjänster**

```
Funktion AWS Azure GCP
Virtuella servrar EC2 VM Compute Engine
Filer S3 Blob Storage Cloud Storage
Databaser RDS SQL Database Cloud SQL
Private Cloud VPC Virtual Network VPC
Serverless Lambda Functions Cloud Functions
```


## IaaS, PaaS och SaaS

```
IaaS: Infrastructure as a Service, där
molntjänstleverantören tillhandahåller infrastruktur
som virtuella servrar och lagring.
PaaS: Platform as a Service, där
molntjänstleverantören tillhandahåller en plattform
för att utveckla och köra applikationer.
SaaS: Software as a Service, där
molntjänstleverantören tillhandahåller färdiga
applikationer som körs i molnet.
Läs mer här: https://aws.amazon.com/what-is-cloud-
computing/
```


## Management console

```
AWS Management Console är en webbaserad
användargränssnitt som ger dig möjlighet att hantera
dina AWS-tjänster.
Du kan använda AWS Management Console för att
skapa, hantera och övervaka dina AWS-resurser.
Du kan också använda AWS Management Console för
att hantera dina användare och deras behörigheter.
Du kan använda AWS Management Console för att
övervaka dina AWS-resurser och få information om
hur de används.
Logga in här: https://aws.amazon.com/console/
```

## Amazon EC

```
Amazon Elastic Compute Cloud (Amazon EC2) är en
webbtjänst som ger dig möjlighet att skapa och
hantera virtuella servrar i molnet.
Du kan använda Amazon EC2 för att köra dina
applikationer i molnet.
Du kan använda Amazon EC2 för att skala upp eller
ner dina servrar beroende på belastningen.
Du kan använda Amazon EC2 för att skapa en virtuell
infrastruktur som passar dina behov.
Läs mer här: https://aws.amazon.com/ec2/
```

## Virtuella webb- och applikationsservrar

```
Servrar som körs på en virtuell maskin i molnet.
Virtuell maskin: En virtuell maskin är en dator som
körs på en fysisk maskin i molnet.
Webbserver: En webbserver är en server som
hanterar HTTP-förfrågningar och levererar webbsidor
till webbläsare.
Applikationsserver: En applikationsserver är en
server som hanterar applikationer och levererar data
till klienter.
Skillnad: En webbserver hanterar bara HTTP-
förfrågningar, medan en applikationsserver kan
hantera flera olika typer av förfrågningar. 16
```

## Infrastrukturfunktioner från "the command

## line"

```
Du kan använda "the command line" för att hantera
dina AWS-resurser.
"The command line" är din CLI, Command Line
Interface. Terminalen i macOS, PowerShell i
Windows, eller Terminal i Linux.
Du kan använda CLI för att skapa, hantera och
övervaka dina AWS-resurser.
Du kan använda CLI för att automatisera dina AWS-
resurser.
Du kan använda CLI för att skapa en virtuell
infrastruktur som passar dina behov.^17
```

## Terraform

```
Terraform är ett verktyg för att skapa, hantera och
övervaka din infrastruktur som kod.
Terraform använder en deklarativ syntax för att
beskriva din infrastruktur, alltså vad du vill ha, inte hur
du ska få det.
Läs mer här: https://www.terraform.io/
```

**Exempel main.tf**

```
resource "aws_instance" "example" {
ami = "ami-0c55b159cbfafe1f0"
instance_type = "t2.micro"
}
```
```
Detta skapar en EC2-instans med AMI
ami-0c55b159cbfafe1f0 och instansstorlek t2.micro.
```
**“**

```
“
```

## Ansible

```
Ansible är ett verktyg för att automatisera din
infrastruktur.
Ansible använder en deklarativ syntax för att beskriva
din infrastruktur, alltså vad du vill ha, inte hur du ska
få det.
Läs mer här: https://www.ansible.com/
```

**Exempel playbook.yml**

- name: Install Apache
  hosts: all
  become: true
  tasks:
- name: Install Apache
  package:
  name: apache 2
  state: present

**“** Detta installerar Apache på alla dina servrar. **“**


## Serverless computing, Lambda

```
Serverless computing är en modell för att köra
applikationer utan att behöva hantera infrastrukturen.
Lambda är en serverless computing-tjänst från AWS.
Du kan använda Lambda för att köra kod utan att
behöva hantera servrar.
Läs mer här: https://aws.amazon.com/lambda/
```

## Övning 1

1. Se över AWS Management Console och välj en tjänst
   som du vill lära dig mer om.
2. Läs om tjänsten på AWS Dokumentation.
3. Svara på följande frågor:
   Vad är tjänsten till för?
   Vilka är de viktigaste funktionerna?
   Hur kan du använda tjänsten i din framtida
   yrkesroll?
   Vad kostar tjänsten?


## Övning 2

1. Installera AWS CLI på din dator:
   https://aws.amazon.com/cli/
2. Skapa en IAM-användare i AWS Management Console
   med fullständiga rättigheter ( AdministratorAccess ).
3. Logga in med IAM-användaren i AWS CLI genom att
   köra aws configure.
4. Testa följa kommandon


_# Se free tier usage_
aws freetier get-free-tier-usage > free-tier-usage.yaml _# Spara ner till fil_

_# Se vilka EC2-instanser som är igång_
aws ec2 describe-instances

_# Visa alla S3-buckets_
aws s3 ls


## Övning 3

1. Testa följande kommando i AWS CLI för att se dina
   kostnader för mars 2024.
2. Skriv ett Java-program som använder AWS SDK för att
   göra samma sak
   Låt användaren mata in start- och slutdatum
   Skriv ut kostnaden för varje dag, vecka och månad

```
aws ce get-cost-and-usage --time-period Start=2024-03-
01,End=20124-03-31 --granularity MONTHLY --metrics
"BlendedCost" "UnblendedCost" "UsageQuantity"
```

# Grundläggande koncept för

# molntjänster


## Vad är molntjänster?

```
Molntjänster är tjänster som tillhandahålls via
internet.
Du kan använda molntjänster för att lagra data, köra
applikationer och hantera din infrastruktur.
Molntjänster kan vara offentliga, privata eller hybrid.
Offentliga: Tillgängliga för alla via internet.
Privata: Endast tillgängliga för en viss organisation.
Hybrid: En blandning av offentliga och privata
molntjänster.
Läs mer här: https://www.ibm.com/cloud/learn/cloud-
computing
```

## Varför använda molntjänster?

```
Molntjänster ger dig möjlighet att köra applikationer
utan att behöva hantera infrastrukturen.
Molntjänster ger dig möjlighet att skala upp eller ner
din infrastruktur beroende på belastningen.
Molntjänster ger dig möjlighet att köra applikationer
på flera olika platser samtidigt.
Molntjänster ger dig möjlighet att använda de senaste
teknikerna utan att behöva investera i egen hårdvara.
```

## Vad är AWS?

```
AWS är en molntjänstplattform från Amazon.
AWS erbjuder över 200 olika tjänster, inklusive
databaser, lagring, nätverk och AI.
AWS har datacenter i över 20 olika länder, inklusive
Sverige.
AWS har över 1 miljon kunder, inklusive Netflix,
Facebook och NASA.
Läs mer här: https://aws.amazon.com/
```

**Azure - Microsoft**

```
Azure är en molntjänstplattform från Microsoft.
Azure erbjuder över 100 olika tjänster, inklusive
databaser, lagring, nätverk och AI.
Azure har datacenter i över 20 olika länder, inklusive
Sverige.
```
**GCP - Google**

```
GCP är en molntjänstplattform från Google.
GCP erbjuder över 100 olika tjänster, inklusive
databaser, lagring, nätverk och AI.
GCP har datacenter i över 20 olika länder, inklusive
Sverige.
```

```
Jämförelse: AWS, Azure och GCP är de tre största
molntjänstplattformarna i världen. De erbjuder
liknande tjänster och priser men har olika styrkor och
svagheter. Välj den plattform som passar dina behov
och din kompetens bäst.
```
**“**

```
“
```

## Vad är en virtuell infrastruktur?

```
En virtuell infrastruktur är en infrastruktur som körs
på en virtuell maskin i molnet.
En virtuell maskin är en dator som körs på en fysisk
maskin i molnet.
En virtuell infrastruktur kan innehålla virtuella servrar,
lagring och nätverk.
En virtuell infrastruktur kan skapas, hanteras och
övervakas via internet.
Exempel: En virtuell infrastruktur kan innehålla en
webbserver, en databasserver och en
applikationsserver.
```


## Gemensam genomgång

1. Skapa en EC2-instans i AWS Management Console.
2. Anslut till EC2-instansen via SSH.
3. Installera Apache på EC2-instansen.
4. Öppna port 80 i säkerhetsgruppen för EC2-instansen.
5. Öppna webbläsaren och skriv in IP-adressen för EC2-
   instansen.

# Grunderna i Cloud Computing

**Virtuella servrar, EC2, infrastrukturfunktioner och**

**management**


- Virtuella servrar och EC


**Virtuella servrar**

```
En virtuell server är en server som körs på en fysisk
server
En fysisk server kan ha flera virtuella servrar
En virtuell server kan ha en egen
operativsysteminstallation
En server som kör Windows kan ha en virtuell server
som kör Linux
En virtuell server kan ha egna inställningar för CPU,
RAM och disk
En virtuell server kan ha egna inställningar för nätverk
```

**EC**

```
EC2 står för Elastic Compute Cloud
EC2 är en tjänst som erbjuds av Amazon Web Services
(AWS)
EC2 är en tjänst för att köra virtuella servrar i molnet
EC2 låter dig starta, stoppa, skala och övervaka
virtuella servrar
Med EC2 kan du köra servrar för
Webbservrar (t.ex. Apache, Nginx)
Databasservrar (t.ex. MySQL, PostgreSQL,
MongoDB)
Applikationsservrar (t.ex. Java, Node.js, Python) 4
```

# Genomgång:

# Windows Server på EC


**Windows Server på EC**

Följ dessa steg för att skapa och logga in på en Windows
EC2-instans på AWS:

```
Logga in på AWS-konsolen med dina
inloggningsuppgifter.
Klicka på Services i navigeringsmenyn högst upp på
skärmen.
Välj EC2 under Compute i listan med tillgängliga
tjänster.
Klicka på Launch Instance för att skapa en ny instans.
Välj någon Windows AMI som operativsystem.
```

**Windows Server på EC**

```
Välj instanstypen __.micro
Ni kan välja en större och snabbare instanstyp så
länge ni inte glömmer att ta bort instansen efteråt.
Kommer ni ihåg att stänga av instansen efteråt så
kan ni starta en __.medium istället.
Konfigurera instansdetaljer. För detta labb kan du
behålla de flesta inställningarna som standard.
Klicka på Add Storage och behåll
standardinställningarna.
Klicka på Add Tags och lägg till en tagg för instansen.
Konfigurera security group genom att antingen skapa
en ny eller välja en befintlig.^7
```

**Windows Server på EC**

```
Gå till Review and Launch Instance.
Skapa en ny Key Pair eller använd en befintlig och
ladda ner den. Klicka på I Acknowledge och sedan
Launch Instance.
Instansen kommer nu att startas.
Klicka på Connect.
Avkryptera lösenordet genom att ange nyckelparet.
```

**Windows Server på EC**

```
Använd Microsoft Remote Desktop för att logga in.
Om du laddar ner en RDP-fil från EC2-instansen blir
det lättare att ansluta.
Grattis! EC2 Windows-instansen bör nu be dig om
användarnamn och lösenord som du kan skriva in och
logga in på instansen.
När du är klar: Testa att lägga upp en webbsida med
IIS genom att följa denna länken:
https://www.guru99.com/deploying-website-iis.html
```
**“**

```
“
```
```
Glöm inte: Städa upp efteråt genom att avsluta EC2-
instansen.
```
**“**

```
“
```

**EC2 AMI**

```
En Amazon Machine Image (AMI) är en mall för att
skapa en instans.
Innehåller information om operativsystem,
programvara och konfiguration.
Du kan skapa en egen AMI från en instans.
Du kan använda en befintlig AMI för att skapa en
instans.
Amazon Linux, Ubuntu, Windows Server, etc.
Innehåller ofta förinstallerad programvara.
Du kan dela en AMI med andra AWS-användare.
```

```
Att skapa en anpassad AMI från en befintlig EC2-
instans är ett sätt att skapa en "golden"-image med
din egen konfiguration som du sedan kan använda för
att snabbt starta nya instanser.
```
**“**

```
“
```

# Genomgång:

# Skapa egen AMI


**Skapa egen AMI**

1. Logga in på AWS-konsolen och välj EC2-tjänsten.
2. Välj den befintliga instansen som du vill använda för
   att skapa din anpassade AMI.
3. Klicka på Actions, välj Image och sedan Create
   Image.


4. I dialogrutan Create Image, ange följande information
   och klicka sedan på Create Image:
   Image name: Ett unikt namn för din AMI.
   Image description: En valfri beskrivning av din AMI.
   No reboot: Denna inställning är inte vald som
   standard. Amazon EC2 stänger av instansen, skapar
   snapshots av eventuellt anslutna volymer, skapar
   och registrerar AMI:n, och startar sedan om
   instansen. Välj No reboot för att undvika att
   instansen stängs av.
5. För att se statusen för din AMI medan den skapas,
   klicka på AMIs.


**Övning**

Skapa en ny instans med en enkel webbsida, skapa sedan
en ny AMI från din instans och försök att starta samma
webbsida på en ny instans genom att använda din AMI.


# Infrastrukturfunktioner och

# management


**Infrastrukturfunktioner**

```
Infrastrukturfunktioner är tjänster som hjälper dig att
hantera och övervaka dina virtuella servrar.
```

**Exempel på infrastrukturfunktioner**

```
Exempel på infrastrukturfunktioner:
Elastic Load Balancer (ELB): Fördelar trafik till flera
EC2-instanser.
Auto Scaling: Startar och stoppar EC2-instanser
baserat på belastning.
CloudWatch: Övervakar prestanda och loggar
händelser.
CloudTrail: Loggar användaraktivitet och API-anrop.
IAM: Hanterar användarbehörigheter och
åtkomstkontroll.
```

**Management**

```
Infrastrukturfunktioner hjälper dig att skapa en säker,
skalbar och pålitlig infrastruktur i molnet.
```

**Elastic Load Balancer (ELB)**

```
Elastic Load Balancer (ELB) är en tjänst
som fördelar trafik till flera EC2-
instanser.
ELB kan hantera stora mängder trafik
och fördela den jämnt över flera
instanser.
ELB kan övervaka hälsotillståndet för
instanserna och ta bort instanser som
inte svarar.
```

**Elastic Load Balancer (ELB)**

```
ELB kan hantera SSL-anslutningar och
avlasta instanserna från att behöva
hantera kryptering.
Du hittar ELB i AWS-konsolen under EC2 -
> Load Balancers.
```

**Auto Scaling**

```
Auto Scaling är en tjänst som startar
och stoppar EC2-instanser baserat på
belastning.
Auto Scaling kan starta nya instanser när
belastningen ökar och stoppa instanser
när belastningen minskar.
```

**Auto Scaling**

```
Auto Scaling kan använda CloudWatch-
metriker för att övervaka belastningen
och fatta beslut om att starta eller
stoppa instanser.
Auto Scaling kan använda Launch
Configurations för att konfigurera
instanser som ska startas.
Du hittar Auto Scaling i AWS-konsolen
under EC2 -> Auto Scaling.
```

**CloudWatch**

```
CloudWatch är en tjänst som övervakar
prestanda och loggar händelser.
CloudWatch kan övervaka CPU-
användning, minnesanvändning,
diskutrymme och nätverkstrafik.
CloudWatch kan skicka larm när
prestandaavvikelser upptäcks.
CloudWatch kan logga händelser och
spara loggdata i en logggrupp.
CloudWatch kan användas för att
övervaka och felsöka applikationer i
realtid.
DuhittarCloudWatchiAWSkonsolen
```
```
24
```

**Launch Templates**

```
Launch Templates är en tjänst som hjälper dig att
skapa och hantera instanskonfigurationer.
Launch Templates innehåller information om
instansstorlek, instanstyp, AMI och
instanskonfiguration.
Launch Templates kan användas för att starta
instanser med samma konfiguration.
Launch Templates kan användas tillsammans med
Auto Scaling för att starta instanser automatiskt.
Du hittar Launch Templates i AWS-konsolen under EC2
-> Launch Templates.
```

**IAM**

```
Identity and Access Management (IAM) är en tjänst
som hanterar användarbehörigheter och
åtkomstkontroll.
IAM kan användas för att skapa användare, grupper
och roller.
IAM kan användas för att ge användare behörigheter
att använda AWS-tjänster.
IAM kan användas för att skapa åtkomstnycklar och
säkerhetscertifikat.
Du hittar IAM i AWS-konsolen under Security, Identity
& Compliance -> IAM.
```

**Utmaning**

1. Skapa en EC2-instans som kör Amazon Linux.
2. Installera OpenJDK på din instans:
   https://stackoverflow.com/a/77517552
3. Skapa en Java-applikation som skriver ut "Hello,
   World!" eller något annat.


**Utmaning (forts.)**

4. Bygg din Java-applikation till en JAR-fil med Maven i
   IntelliJ.
5. Ladda upp din Java-applikation med FTP:
   https://stackoverflow.com/a/17134004
6. Kör din Java-applikation på din EC2-instans med
   kommandot java -jar app.jar (ersätt app.jar med
   namnet på din JAR-fil).


# Grunderna i Cloud Computing


# Auto Scaling


## Elastic Load Balancer (ELB)

```
Elastic Load Balancer (ELB) är en tjänst som
fördelar trafik till flera EC2-instanser.
ELB kan hantera stora mängder trafik och fördela
den jämnt över flera instanser.
ELB kan övervaka hälsotillståndet för instanserna
och ta bort instanser som inte svarar.
ELB kan hantera SSL-anslutningar och avlasta
instanserna från att behöva hantera kryptering.
Du hittar ELB i AWS-konsolen under EC2 -> Load
Balancers.
```

## Auto Scaling

```
Auto Scaling är en tjänst som startar och
stoppar EC2-instanser baserat på belastning.
Auto Scaling kan använda CloudWatch för att
övervaka belastningen och starta eller stoppa
instanser.
Auto Scaling kan använda Launch
Configurations för att konfigurera instanser
som ska startas.
Du hittar Auto Scaling i AWS-konsolen under EC
-> Auto Scaling.
```

## CloudWatch

```
CloudWatch är en tjänst som övervakar
prestanda och loggar händelser.
CloudWatch kan övervaka CPU-användning,
minnesanvändning, diskutrymme och
nätverkstrafik.
CloudWatch kan skicka larm när
prestandaavvikelser upptäcks.
CloudWatch kan logga händelser och spara
loggdata i en logggrupp.
Du hittar CloudWatch i AWS-konsolen under
Management & Governance -> CloudWatch.
```

## Launch Templates

```
Launch Templates är en tjänst som hjälper dig att
skapa och hantera instanskonfigurationer.
Launch Templates innehåller information om
instansstorlek, instanstyp, AMI och
instanskonfiguration.
Launch Templates kan användas för att starta
instanser med samma konfiguration.
Launch Templates kan användas tillsammans med
Auto Scaling för att starta instanser automatiskt.
Du hittar Launch Templates i AWS-konsolen under EC
-> Launch Templates.
```

## Driftsätt en webbapp med Auto Scaling

1. Skapa en applikation, bygg den till en JAR-fil och ladda
   upp den till en ec2-instans.
   Installera Java & MySQL på din instans.
   Ladda upp din JAR-fil med FTP.
   Testa att starta din applikation med
   java -jar app.jar.
   Skapa en service för att starta din applikation
   automatiskt vid omstart
   (https://medium.com/@intruder2021/deploy-spring-
   boot-jar-as-a-system-service-on-linux-
   b2d65cb6e7e1)


2. Skapa en AMI av din instans.
3. Skapa en Launch Template för att konfigurera
   instanser som ska startas.
4. Skapa en Auto Scaling Group och koppla den till din
   Launch Template.
5. Skapa en Load Balancer och koppla den till din Auto
   Scaling Group.


# Terraform


## Terraform

```
Terraform är ett verktyg för att skapa, hantera och
övervaka din infrastruktur som kod.
Läs mer här: https://www.terraform.io/
```
**Exempel main.tf**

```
resource "aws_instance" "example" {
ami = "ami-0c55b159cbfafe1f0"
instance_type = "t2.micro"
}
```
```
Detta skapar en EC2-instans med AMI
ami-0c55b159cbfafe1f0 och instansstorlek t2.micro.
```
**“**

```
“
```

## Steg 1: Förbered din utvecklingsmiljö

1. Installera Terraform: Besök Terraform's officiella
   nedladdningssida och följ instruktionerna för din
   operativsystem.
2. Installera AWS CLI: Gå till AWS CLI installationsguide
   och följ instruktionerna. Detta gör att du kan
   interagera med AWS-tjänster via kommandoraden.
3. Konfigurera AWS CLI: Kör aws configure i din terminal
   och ange dina AWS-credentials (Access Key ID och
   Secret Access Key) samt default region och output
   format.


## Steg 2: Skapa en Terraform-konfiguration

1. Skapa en Terraform-konfigurationsfil: Skapa en ny
   fil (t.ex. main.tf ) i din Terraform-mapp och lägg till
   Terraform-konfigurationen för att skapa en EC2-
   instans.
   Se nästa slide för exempel på en Terraform-
   konfiguration.

**“**

```
“
```

resource "aws_network_interface" "example_nic" {
security_groups = ["sg-010ee42dede9eb4fa"]
subnet_id = "subnet-a2a059cb"
tags = {
Name = "example-interface"
}
}
resource "aws_instance" "example" {
ami = "ami-01dad638e8f31ab9a"
instance_type = "t3.micro"
key_name = "jensen-server-key"
ebs_optimized = true
network_interface {
network_interface_id = aws_network_interface.example_nic.id
device_index = 0
}
tags = {
Name = "terraform-amazon-linux"
}
}


## Steg 3: Driftsätt din infrastruktur

1. Initialisera Terraform: Kör terraform init i din
   Terraform-mapp för att initiera Terraform och ladda
   ner nödvändiga providers.
2. Planera och applicera din infrastruktur: Använd
   terraform plan för att se en förhandsvisning av de
   ändringar som kommer att göras i din infrastruktur.
   Om allt ser bra ut, applicera konfigurationen med
   terraform apply.


# Ansible


## Ansible

```
Ansible är ett verktyg för att automatisera din
infrastruktur.
Ansible använder en deklarativ syntax för att beskriva
din infrastruktur, alltså vad du vill ha, inte hur du ska
få det.
Läs mer här: https://www.ansible.com/
```

**Exempel playbook.yml**

- name: Install Apache
  hosts: all
  become: true
  tasks:
- name: Install Apache
  package:
  name: apache
  state: present

**“** Detta installerar Apache på alla dina servrar. **“**


## Förberedelser

Innan du börjar, se till att du har följande förberett:

1. Ansible installerat på din lokal maskin. Om du inte
   har Ansible installerat, besök Ansible's
   installationsguide.
2. En AWS-konto och AWS CLI konfigurerat på din
   maskin. Om du behöver hjälp med detta, se AWS CLI
   konfigurationsguide.
3. En EC2-instans upprättad i AWS. Anteckna instansens
   IP-adress och se till att du har en SSH-nyckel
   associerad med instansen.


## Steg 1: Skapa en Ansible Playbook

En playbook i Ansible definierar de uppgifter som ska
utföras på dina managed nodes (i detta fall, din EC2-
instans).

1. Skapa en fil på din lokal maskin där du har Ansible
   installerat. Du kan döpa filen till något beskrivande,
   som install_apache.yml.
2. Öppna filen i en textredigerare och lägg till följande
   innehåll:


- --
- name: Install Apache on an AWS EC2 instance
  hosts: all
  become: yes
  tasks:
- name: Update apt-get repo and cache
  apt:
  update_cache: yes
  cache_valid_time: 3600
  when: ansible_os_family == 'Debian'
- name: Install Apache
  apt:
  name: apache
  state: present
  when: ansible_os_family == 'Debian'


Föregående slide är en grundläggande playbook för att
installera Apache på en Debian-baserad distribution
(som Ubuntu).


## Steg 2: Definiera din Inventory

Ansible behöver veta på vilka maskiner den ska köra
playbook. Detta görs genom en inventory-fil.

1. Skapa en fil som heter hosts i samma katalog som
   din playbook.
2. Lägg till din EC2-instans IP-adress i denna fil. Du kan
   ange ett gruppnamn om du vill. T.ex.:
   [webserver]
   your_ec2_ip ansible_ssh_private_key_file=path/to/your/private/key ansible_user=your_ssh_user


```
Ersätt your_ec2_ip med IP-adressen till din EC2-
instans, path/to/your/private/key med sökvägen till din
SSH-nyckel, och your_ssh_user med användarnamnet
(ofta ec2-user för Amazon Linux AMI eller ubuntu för
Ubuntu).
```
**“**

```
“
```

## Steg 3: Kör din Playbook

Nu när du har din playbook och inventory-fil, är det dags
att köra playbook mot din EC2-instans.

1. Öppna en terminal och navigera till katalogen där din
   playbook och inventory-fil finns.
2. Kör playbook med följande kommando:

```
ansible-playbook -i hosts install_apache.yml
```
```
Detta kommer att köra din playbook på din EC2-
instans och installera Apache.
```
**“**

```
“
```

## Steg 4: Verifiera Installationen

När Ansible är klar, bör Apache vara installerat och köra
på din EC2-instans. Du kan verifiera detta genom att
besöka din EC2-instans IP-adress i en webbläsare. Du bör
se Apache's standard välkomstsida.

Grattis! Du har nu använt Ansible för att automatisera
installationen av Apache på en Amazon EC2-instans


# Serverless computing

## AWS Lambda


## Serverless computing, Lambda

```
Serverless computing är en modell för att köra
applikationer utan att behöva hantera infrastrukturen.
Lambda är en serverless computing-tjänst från AWS.
Du kan använda Lambda för att köra kod utan att
behöva hantera servrar.
Läs mer här: https://aws.amazon.com/lambda/
```

## Steg 1: Skapa en S3 Bucket

1. Logga in på AWS Management Console.
2. Gå till S3-tjänsten och skapa en ny bucket. Anteckna
   bucket-namnet för senare användning. Aktivera inte
   blockering av all offentlig åtkomst om du vill att
   bilderna ska vara offentligt tillgängliga.
3. Inom din bucket, skapa två mappar: en för
   uppladdningar (t.ex. uploads ) och en för de beskärda
   bilderna (t.ex. cropped ).


## Steg 2: Skapa en Lambda-funktion

1. Gå till Lambda-tjänsten i AWS Management Console.
2. Klicka på "Create function" och välj "Author from
   scratch".
3. Ge din funktion ett namn, till exempel CropImages.
4. Välj en runtime, till exempel Python 3.8.
5. Skapa en ny roll under "Change default execution role"
   som har tillåtelse att läsa från och skriva till S3-
   buckets.
6. Klicka på "Create function".


## Steg 3: Lägg till S3-trigger

1. I din Lambda-funktion, klicka på "Add trigger".
2. Välj S3 som triggerkälla.
3. Välj din S3-bucket och ange prefixet (mappen) där
   uppladdningar kommer att ske, till exempel uploads/.
4. Ange eventtypen till "All object create events".
5. Spara triggern.


## Steg 4: Lägg till kod för att beskära bilder

1. I Lambda-funktionens editor, ersätt den befintliga
   koden med en skript för att beskära bilder. Här är ett
   exempel i Python som använder Pillow biblioteket:


```
importfrom PIL boto3import Image
import io
s3_client = boto3.client('s3')
def laform record bda_handliner event[(event, c'Records'ontext):]:
bucket = record[ key = record['s3']['s3''object']['bucket']['key']['name'] ]
```
(^) _# Hämta bilden från S3_
fileobj = s3_client.get_object(Bucket=bucket, Key=key) file_content = fileobj['Body'].read()
(^) _# Öppna bilden och beskär den_
image = Image. cropped_image = image.crop((open(io.BytesIO(file_content)) 0 , 0 , 800 , 800 )) _# Exempel på beskärning_
(^) _# Spara den beskärda bilden till ett bytesobjekt_
in_mem_file = io.BytesIO() cropped_image.save(in_mem_file, format=image.format)
in_mem_file.seek( 0 )
(^) new_key = _# Ladda upp den beskärda bilden till en annan mapp_ f"cropped/{key}"
s3_client.put_object(Bucket=bucket, Key=new_key, Body=in_mem_file)
Se till att Lambda-funktionen har tillräckliga IAM-
rättigheterförattkunnaläsaochskrivatillS3-bucket
**“**
32


## Steg 5: Deploya och Testa

1. Klicka på "Deploy" för att spara din Lambda-funktion.
2. Testa din setup genom att ladda upp en bild till
   uploads/ mappen i din S3-bucket.
3. Kontrollera cropped/ mappen för att se den beskärda
   bilden.


# Övningar / Utmaningar

## 1. Kör en Java-applikation på en EC2-instans


## Utmaning - Kör en Java-applikation på en EC2-

## instans

1. Skapa en EC2-instans som kör Amazon Linux.
2. Installera OpenJDK på din instans:
   https://stackoverflow.com/a/77517552
3. Skapa en Java-applikation som skriver ut "Hello,
   World!" eller något annat.
4. Bygg din Java-applikation till en JAR-fil med Maven i
   IntelliJ.
5. Ladda upp din Java-applikation med FTP:
   https://stackoverflow.com/a/17134004
6. Kör din Java-applikation på din EC2-instans med
   kommandot java -jar app.jar (ersätt app.jar med

```
35
```

# Övningar / Utmaningar

## 2. Driftsättning av webbapplikation


## Utmaning - Driftsättning av webbapplikation

En viktig del av molntjänster är att kunna använda olika
tekniker för att göra samma sak och försöka förstå
skillnaderna mellan dem. I denna utmaning ska ni
försöka driftsätta en enkel webbapplikation på en EC2-
instans på olika sätt.

Applikationen ni ska driftsätta är samma som ni fått för
inlämningsuppgiften.


## Utmaning - Driftsättning av webbapplikation

Skriv ner en guide för varje driftsättningsmetod som
beskriver stegen ni har tagit för att driftsätta
webbapplikationen, denna kommer vara viktig för er
inlämning. Glöm inte att stänga ner och ta bort
resurserna ni startar mellan varje driftsättningsmetod.


## Utmaning - Driftsättning av webbapplikation

1. Manuell driftsättning: Installera Java och MySQL på
   en EC2-instans och driftsätt webbapplikationen på en
   och samma instans.
   Guide
2. Separat driftsättning: Installera Java på en EC2-
   instans och MySQL på en annan instans. Driftsätt
   webbapplikationen på Java-instansen och konfigurera
   den att ansluta till MySQL-instansen.
   Guide


3. Docker driftsättning: Driftsätt webbapplikationen i
   med docker-compose för att köra Java och MySQL i
   separata containrar men på samma instans.
   Guide
4. Elasitc Beanstalk: Driftsätt webbapplikationen med
   Elastic Beanstalk och konfigurera den att använda en
   MySQL-databas.
   Guide


## Utmaning - Driftsättning av webbapplikation

```
Lyckas ni genomföra alla fyra driftsättningsmetoder är
nästa utmaning att försöka utvärdera skillnaderna
mellan dem och försöka förstå vilka för- och nackdelar
de har. Efter det kan ni försöka utveckla vidare på
webbapplikationen och lägga till CRUD-funktionalitet
för att testa driftsättningen ytterligare.
```
**“**

```
“
```

# Grunderna i Cloud Computing


# Terraform


## Terraform

### Terraform är ett verktyg för att skapa, hantera och

### övervaka din infrastruktur som kod.

### Läs mer här: https://www.terraform.io/

### Exempel main.tf

#### resource "aws_instance" "example" {

#### ami = "ami-0c55b159cbfafe1f0"

#### instance_type = "t2.micro"

#### }

### Detta skapar en EC2-instans med AMI

### ami-0c55b159cbfafe1f0 och instansstorlek t2.micro.

###### “

###### “


## Steg 1: Förbered din utvecklingsmiljö

### 1. Installera Terraform: Besök Terraform's officiella

### nedladdningssida och följ instruktionerna för din

### operativsystem.

### 2. Installera AWS CLI: Gå till AWS CLI installationsguide

### och följ instruktionerna. Detta gör att du kan

### interagera med AWS-tjänster via kommandoraden.

### 3. Konfigurera AWS CLI: Kör aws configure i din terminal

### och ange dina AWS-credentials (Access Key ID och

### Secret Access Key) samt default region och output

### format.


## Steg 2: Skapa en Terraform-konfiguration

### 1. Skapa en Terraform-konfigurationsfil: Skapa en ny

### fil (t.ex. main.tf ) i din Terraform-mapp och lägg till

### Terraform-konfigurationen för att skapa en EC2-

### instans.

### Se nästa slide för exempel på en Terraform-

### konfiguration.

###### “

###### “


resource "aws_network_interface" "example_nic" {

security_groups = ["sg-010ee42dede9eb4fa"]

subnet_id = "subnet-a2a059cb"

tags = {

Name = "example-interface"

}

}

resource "aws_instance" "example" {

ami = "ami-01dad638e8f31ab9a"

instance_type = "t3.micro"

key_name = "jensen-server-key"

ebs_optimized = true

network_interface {

network_interface_id = aws_network_interface.example_nic.id

device_index = 0

}

tags = {

Name = "terraform-amazon-linux"

}

}


## Steg 3: Driftsätt din infrastruktur

### 1. Initialisera Terraform: Kör terraform init i din

### Terraform-mapp för att initiera Terraform och ladda

### ner nödvändiga providers.

### 2. Planera och applicera din infrastruktur: Använd

### terraform plan för att se en förhandsvisning av de

### ändringar som kommer att göras i din infrastruktur.

### Om allt ser bra ut, applicera konfigurationen med

### terraform apply.


# Ansible


## Ansible

### Ansible är ett verktyg för att automatisera din

### infrastruktur.

### Ansible använder en deklarativ syntax för att beskriva

### din infrastruktur, alltså vad du vill ha, inte hur du ska

### få det.

### Läs mer här: https://www.ansible.com/


### Exempel playbook.yml

- name: Install Apache

#### hosts: all

#### become: true

#### tasks:

- name: Install Apache

#### package:

#### name: apache

#### state: present

### Detta installerar Apache på alla dina servrar.

###### “ “


## Förberedelser

### Innan du börjar, se till att du har följande förberett:

### 1. Ansible installerat på din lokal maskin. Om du inte

### har Ansible installerat, besök Ansible's

### installationsguide.

### 2. En AWS-konto och AWS CLI konfigurerat på din

### maskin. Om du behöver hjälp med detta, se AWS CLI

### konfigurationsguide.

### 3. En EC2-instans upprättad i AWS. Anteckna instansens

### IP-adress och se till att du har en SSH-nyckel

### associerad med instansen.


## Steg 1: Skapa en Ansible Playbook

### En playbook i Ansible definierar de uppgifter som ska

### utföras på dina managed nodes (i detta fall, din EC2-

### instans).

### 1. Skapa en fil på din lokal maskin där du har Ansible

### installerat. Du kan döpa filen till något beskrivande,

### som install_apache.yml.

### 2. Öppna filen i en textredigerare och lägg till följande

### innehåll:


- name: Install Apache on an AWS EC2 instance

#### hosts: all

#### become: yes

#### tasks:

- name: Update apt-get repo and cache

#### apt:

#### update_cache: yes

#### cache_valid_time: 3600

#### when: ansible_os_family == 'Debian'

- name: Install Apache

#### apt:

#### name: apache

#### state: present

#### when: ansible_os_family == 'Debian'


### Föregående slide är en grundläggande playbook för att

### installera Apache på en Debian-baserad distribution

### (som Ubuntu).


## Steg 2: Definiera din Inventory

### Ansible behöver veta på vilka maskiner den ska köra

### playbook. Detta görs genom en inventory-fil.

### 1. Skapa en fil som heter hosts i samma katalog som

### din playbook.

### 2. Lägg till din EC2-instans IP-adress i denna fil. Du kan

### ange ett gruppnamn om du vill. T.ex.:

[webserver]

your_ec2_ip ansible_ssh_private_key_file=path/to/your/private/key ansible_user=your_ssh_user


### Ersätt your_ec2_ip med IP-adressen till din EC2-

### instans, path/to/your/private/key med sökvägen till din

### SSH-nyckel, och your_ssh_user med användarnamnet

### (ofta ec2-user för Amazon Linux AMI eller ubuntu för

### Ubuntu).

###### “

###### “


## Steg 3: Kör din Playbook

### Nu när du har din playbook och inventory-fil, är det dags

### att köra playbook mot din EC2-instans.

### 1. Öppna en terminal och navigera till katalogen där din

### playbook och inventory-fil finns.

### 2. Kör playbook med följande kommando:

#### ansible-playbook -i hosts install_apache.yml

### Detta kommer att köra din playbook på din EC2-

### instans och installera Apache.

###### “

###### “


## Steg 4: Verifiera Installationen

### När Ansible är klar, bör Apache vara installerat och köra

### på din EC2-instans. Du kan verifiera detta genom att

### besöka din EC2-instans IP-adress i en webbläsare. Du bör

### se Apache's standard välkomstsida.

### Grattis! Du har nu använt Ansible för att automatisera

### installationen av Apache på en Amazon EC2-instans


# AWS Lambda

## AWS Lambda


## 1. IAM-roll

### Skapa en IAM-roll för din Lambda-funktion med åtkomst

### till S3. Detta gör du i AWS IAM-konsolen:

### Navigera till "Roles" och klicka på "Create role".

### Välj "Lambda" som tjänst som använder rollen och

### klicka på "Next: Permissions".

### Lägg till "AmazonS3FullAccess" eller skapa en mer

### begränsad policy om du föredrar det.

### Slutför skapandet av rollen.

### Lägg även till "AWSLambdaBasicExecutionRole" för att

### ge Lambda-funktionen grundläggande behörigheter.


## 2. S3-bucket

### Skapa en S3-bucket i AWS-konsolen där du kommer att

### ladda upp dina bilder. Notera bucketens namn och

### använd det i din Lambda-funktion.


## 3. Projekt och beroenden

### Skapa ett nytt Maven-projekt och lägg till följande

### beroenden

### com.amazonaws/aws-lambda-java-core

### com.amazonaws/aws-lambda-java-events

### com.amazonaws/aws-java-sdk-s3

### com.drewnoakes/metadata-extractor

### org.imgscalr/imgscalr-lib

### Uber JAR plugin:

### https://maven.apache.org/plugins/maven-shade-

### plugin/examples/includes-excludes.html


## 4. Skapa Lambda-funktionen

### Skapa en klass som implementerar

### RequestHandler<S3Event, String> -interfacet från AWS

### Lambda Java-kärnbiblioteket.

##### public class ImageResizer implements RequestHandler<S3Event, String> {

##### private String result = "";

##### public String handleRequest(S 3 Event event, Context context) {

##### event.getRecords().forEach(eventConsumer);

##### return result;

##### }

##### // ...


###### // ...

###### private static BufferedImage scaleImage(S 3 Object s 3 Object) throws IOException {

###### BufferedImage img = ImageIO.read(s3Object.getObjectContent());

###### return Scalr.resize(img, 720 );

###### }

###### }


_// ..._

private final Consumer<S3EventNotification.S3EventNotificationRecord> eventConsumer = record -> {
String bucket = record.getS3().getBucket().getName();
String key = record.getS3().getObject().getKey().replace('+', ' ');

if(!key.startsWith("input/")){
result += "Skip: " + key + "\n\n";
return;
}

AmazonS3 s 3 Client = AmazonS3ClientBuilder.standard().build();

try {
S3Object s 3 Object = s3Client.getObject(new GetObjectRequest(bucket, key));
BufferedImage scaledImg = scaleImage(s3Object);

ByteArrayOutputStream os = new ByteArrayOutputStream();
ImageIO.write(scaledImg, "jpg", os);
byte[] buffer = os.toByteArray();
InputStream is = new ByteArrayInputStream(buffer);

ObjectMetadata metadata = new ObjectMetadata();
metadata.setContentLength(buffer.length);
metadata.setContentType("image/jpeg");

_// BUGG: sparas som "resized/input/..."_
s3Client.putObject(bucket, "resized/" + key, is, metadata);

result += "Resized: " + key + "\n\n";
} catch (Exception e) {
result += e + "\n\n";
}
};

_// ..._


## 5. Paketera koden

### Använd Maven för att paketera din applikation till en jar-

### fil.

## 6. Skapa Lambda-funktionen i AWS

### Gå till Lambda-konsolen och skapa en ny funktion. Välj

### "Author from scratch" och konfigurera den med den IAM-

### roll du skapade tidigare. För "Runtime", välj Java 21.

## 7. Ladda upp din jar-fil

### Under funktionens "Code" tab, ladda upp din jar-fil som

### du skapade med Maven.


## 8. Konfigurera en trigger

### Konfigurera en S3-trigger för din Lambda-funktion så att

### den aktiveras varje gång en bild läggs till i din bucket.

## 9. Testa din funktion

### Ladda upp en bild till din S3-bucket och se om din

### Lambda-funktion kör korrekt. Du kan se loggarna i

### CloudWatch.




# BageriAwsApp
