                 Vehicle
                    |
          +---------+---------+
          |         |         |
        Trotro     Taxi   IntercityBus
                              |
                            VipBus


error: getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
overridden method is final

this is because the error occurs because the getRegistrationNumber() method in Vehicle was 
declare using the final keyword. and the final keyword prevents a method from being overriden by 
class. 


I used an AI tool for the drawing the class heirachy 
also used it to explain some of the return values for some of the overide sections 