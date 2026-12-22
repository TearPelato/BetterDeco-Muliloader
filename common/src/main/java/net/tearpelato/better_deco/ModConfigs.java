package net.tearpelato.better_deco;

import net.tearpelato.craftcorelib.api.config.ConfigBuilder;
import net.tearpelato.craftcorelib.api.config.ConfigType;
import net.tearpelato.craftcorelib.api.config.ConfigValue;

public class ModConfigs {

    public static ConfigValue<Boolean> allowAllLiquids;
    public static ConfigValue<Integer> capacitySink;
    public static ConfigValue<Integer> capacityBasin;
    public static ConfigValue<Integer> capacityBath;
    public static ConfigValue<Integer> capacityToilet;
    public static ConfigValue<Double> rotationSpeedOfficeChair;
    public static ConfigValue<Boolean> autoDelete;

    public static final ConfigBuilder BUILDER = new ConfigBuilder(Constants.MOD_ID, ConfigType.SERVER);

    public static void init() {

        BUILDER.start("fluid");
        //Sink
        BUILDER.start("sink");
        allowAllLiquids = BUILDER.comment("allow_all_liquids").defineBoolean("allow_all_liquids", false);
        capacitySink = BUILDER.comment("sink_capacity").defineInt("sink_capacity",3,1,5);
        BUILDER.end();
        //Basin
        BUILDER.start("basin");
        capacityBasin = BUILDER.comment("basin_capacity").defineInt("basin_capacity",3,1,5);
        BUILDER.end();
        //BathTube
        BUILDER.start("bath");
        capacityBath = BUILDER.comment("bath_capacity").defineInt("bath_capacity",10,1,13);
        BUILDER.end();
        //Toilet
        BUILDER.start("toilet");
        capacityToilet = BUILDER.comment("toilet_capacity").defineInt("toilet_capacity",1,1,3);
        BUILDER.end();
        BUILDER.end();

        BUILDER.start("misc");

        BUILDER.start("office_chair");
        rotationSpeedOfficeChair = BUILDER.defineDouble("rotation_speed",4.0,1.0,10.0);
        BUILDER.end();

        BUILDER.start("trash_can");
        autoDelete = BUILDER.defineBoolean("auto_delete", true);
        BUILDER.end();

        BUILDER.end();


        BUILDER.build();
    }

}
