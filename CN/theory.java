
/* basics on cn

it is telecommunication framework that allow digital devices to exchange data wired or wireless to share resources such as hardware and software
collection of autonomous components connected by single technology...networks vary in sizes, shapes, forms 
most prominent eg: internet

DATA communication me 5 cheeze honaa zruriii h:

1: message
2: sender
3: receiver
4: transmission medium: wired or wireless, which cable, which medium
5: protocols: set of rules that governs data communication

acha network ptaa ksee krege? depends on:
1: delivery : must deliver to crrect destination
2: accuracy: data accurate without error
3: timeliness: in timee, realtime hona chahieee...real time me after time is uselsss
4: jitter: speed to theek h mismatch h packets me...uneven delay between packets/variation.....eg mismatch in video and audio


transmission modes:
simplex --> one direction only, unidirectional, radio/mouse
            entire capacity of channel to send data in one direction

half duplex --> transmit and receive but one at a time....walkie talkie ki trhh one way road
                one sending other receiving
                the entire capacity is taken over by who is sending

full duplex --> both 2 way both at same time...2 separate one way roads connection
                whole capacity divided...eg awaz ari h but jaa ni ri aisa kchh


network criteria:

1: performance: transit time, response, capabilities
2: realiability: freq of failure, time taken to resolve from failure
3: security: protect data from unauth acess from damage and development

types of connection:

1) point to point: direct dedicated link between 2 devices, most uses actual wire or cable to connect
                   but other like microwave and satellite also exists
2) multipoint: more than 2 devices share a single link


TOPOLOGY:
physical layout of network: wired or wireless b hoskte h...geometric representation bw links and networking devices

1) mesh: everybody connected to everybody ...if n devices ek device p kitne connection? n-1
         total h tooo n*(n-1)/2 ...divide by 2 kyukiii we are counting 2 timess

         advantage: traffic issue, reliable even if down, privacy, fault identify
         problem: installation, high wiring buld, expensive hardware requirements so impossibleee

2) star: central hub se connect hokee point to point link hota h that manages communication bw devices
         fyda: install easy, reconfigure, faults, robust and less expensive
         nuksaan: central p depend if that fails then sb fail, require more cabling, no priavte com bw 2 as hub p jara data

3) bus : multipoint topology one long cable as backbone connecting all devices
         devices connect to backbone via droplines and taps

         fyda: easy to install, less cabling
         nuksaan: faults difficult to isolate, break in bus all transmission, challenge to add new devices

4) ring topology: each device connect directly to 2 adjacent device closed loop, data travel one direction until reach destination
                  each device acts as repeater, regenerate signal before passing to next

                  fyda: simple install and reconfiguration, easy fault isolation
                  nuksaan: a single failure like disables device can cause disruption
 */

/* osi model and 7 layer overview

mission: 2 computers diff hoskte h hardware software but communication kraani h
ek tarikaa hota h communication krneee meee

OSI model : open system interconnection
sari problems divided into layers
hrr layers ki duty fixx
protocols inhi se bntee h ye ek overviewww hojataa h

hrr ek layer mee alg alg protocols hotee h
yee layers bss principles btata h....mission same aapas me connect krr paeee

ek application to dusri application layer?

application -> presentation -> session -> transport -> network -> data link -> physical
and then dusre device me revese process se data jataa h

every layer attach header to it..dabbe k dabbe ke andrr dabbaaa lgaegaaaa then dusre device mee sb apna apna header htata jaegaa and thenn data uprr phoch jaegaa

each layer is a collection of protocols ye ni ki application layer me chrome, firefox aegaa noo protocols aegeee taki applications work krr paee

eg: sending data to server

key responsibilities:

1) physical layer: hardware side h, transmission medium kaisa h, sine cosine rep iska dhyaan is layer me
                   raw bit stream ko convert krna into signal for transmission
                   no of bits transmitted per second
                   line configuration: point to point h yaa, shared yaa, bus ya kaisee manage hoga
                   physical topology
                   trnsmission mode : simplex, full, half h

2) data link: responsible for realiable transmission of data
              framing: break krna data ko based on capacity of networks
              physical address: header and tailer attach
              access control ki jb sbb data bhjre ho only one has a control at a time (csma,ca,aloha etc)
              flow control : rate of transmission ki overwhelm na hojae receiver eg sliding window, goback, arq etc
              error control : detects and transmits damaged or lost frames taki duplicates naa aeee
              (packets diff name: here frames, transport me segments, network me datagrams)       
              has ip addressing alr (logical done) to physical addressing hoti h mac adress: 12 digit jo usee hota h 
           NIc card me hota h b...frame bhjta h software through to local media-- physical links
           2 func: access media and then do the check, controls how data places and recieves        

3) network: source to destination: end to end delivery by ip adress logical addressing
            hrr kisiko unique address
            one computer to another : packets, logical addressing as unique, path determination, routingg kse dataa jataa h
               kis network p jaraa h and thenn kis device p jaanaa h based on ip addressing
               path determination: choose best possible pathh like ospf, bgp

4) transport layer: port and seq number: segments me hotee h
                    segment and reassembly
                    jitni bhi res data link local network p krtaa yee accross internet krtaa h
                    congestion, error, flow saree kaam
                    reliability through segmentation, flow control and error control
                 divided to segments each has src and destination port (network application) and seq number (order)
                 flow: amount of data transmitted
                 error: if data lost then uses checksum, corrupted, ARQ
                 protocls are tcp/udp etcc connection vs connectionless, slow vs faster,

5) session layer: each activity runs smoothly, setting up and managing connection, termination or start to connection
               helper ki trh jse api to setup connection, eg netbios
               server performs authentication before connection...then conn k bdd authorization krnaa 
               keeps track of files downloaded: webpage me text images data packets ki trhh rkhtaa h
               session mgmt, auth, authorization, syncrhonise, timesession

6) presentation layer: receives data and converts to machine code and translate, reduce number of bits is called compression (lossy/lossless)
                    before transmission encrypted bhi hojataa h taki security hojaeee ssl protocol for encryption/decryption

                    translation, compression and encryption yee kaam h

7) application layer: used by network applications like chrome etc ye use krte h app layer protocols jse http, https use krteee
                   basis for all network services jse file transfer is ftp, email is smtp, virtual telnet, web surfing https
 */

/* INTRO TO DATA LINK LAYER:

div into 2 parts: MAC (media access control),logical link control (llc)

MAC: defines specific access method for each lan, take care of addresssing for eg csma/cd as media access methodf
llc: flow control, error control, all framing duties
framing handled in both layers

protocols:
connection less protocol: frames are sent without connection, each frame is independent....no dependency may or may not be wired

connection: connection esta, then communication and then connection terminate,....ordering ka dhyaan

switching: ek network se dusre nodes me data phochaana 2types: circuit and packets switching....packets into datagram and virtual approach

circuit switching: dedicated path bw sender and receiver, no traffic masla, constant bit delay and guarantees specific data rate
                   lgana tough but once setup then no delays

                   2 types: time division mutiplexing: kiii itni times divide krdena ki 5 minn hi milegiii
                            frequency division multiplexing: ki itni freqq mee hi btt krrskte ho

                    zyada se zyadaa sharing ni hosktii, sb isolatee hojatee h


packet switching: hrr data into packets no reserve rassta...fixed or variablee
                  no time or bandwidth, sb apnaa jaaree h delays km bss traffic and collision hoskta h 

                  virtual: mn hi mn fixx krdoo ki virtual network
                  datagram: koi bhi kahi se raastaaa


media access control:



 */