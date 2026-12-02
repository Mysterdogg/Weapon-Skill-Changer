{$CLEO .cs}
Alloc($PLAYER_CHAR, 2)
Alloc($PLAYER_ACTOR, 3)

script_name "WSKILL"
0@ = 105
1@ = 99
2@ = 102
3@ = 100
4@ = 101
5@ = 103
6@ = 97
7@ = 50
8@ = 1
9@ = 0
24@ = 2000
gosub @WSKILL_1909

:WSKILL_95
wait 0
if and
  is_player_playing $PLAYER_CHAR
  not is_char_in_any_car $PLAYER_ACTOR
goto_if_false @WSKILL_95
if 
  9@ > 0
goto_if_false @WSKILL_154
if 
  is_key_pressed 9@
goto_if_false @WSKILL_95

:WSKILL_154
set_lvar_int_to_lvar_int 23@ = 0@
gosub @WSKILL_639
if 
  21@ == 1
goto_if_false @WSKILL_201
gosub @WSKILL_689
goto @WSKILL_612

:WSKILL_201
set_lvar_int_to_lvar_int 23@ = 1@
gosub @WSKILL_639
if 
  21@ == 1
goto_if_false @WSKILL_248
gosub @WSKILL_780
goto @WSKILL_612

:WSKILL_248
set_lvar_int_to_lvar_int 23@ = 2@
gosub @WSKILL_639
if 
  21@ == 1
goto_if_false @WSKILL_295
gosub @WSKILL_871
goto @WSKILL_612

:WSKILL_295
set_lvar_int_to_lvar_int 23@ = 3@
gosub @WSKILL_639
if 
  21@ == 1
goto_if_false @WSKILL_342
gosub @WSKILL_920
goto @WSKILL_612

:WSKILL_342
set_lvar_int_to_lvar_int 23@ = 4@
gosub @WSKILL_639
if 
  21@ == 1
goto_if_false @WSKILL_389
gosub @WSKILL_1560
goto @WSKILL_612

:WSKILL_389
set_lvar_int_to_lvar_int 23@ = 5@
gosub @WSKILL_639
if 
  21@ == 1
goto_if_false @WSKILL_507
13@ = 1000
gosub @WSKILL_1485
if 
  8@ == 1
goto_if_false @WSKILL_612
print_string_now "ALL WEAPON SKILLS: ~g~HITMAN~w~ (1000)" {time} 24@
goto @WSKILL_612

:WSKILL_507
set_lvar_int_to_lvar_int 23@ = 6@
gosub @WSKILL_639
if 
  21@ == 1
goto_if_false @WSKILL_95
13@ = 0
gosub @WSKILL_1485
if 
  8@ == 1
goto_if_false @WSKILL_612
print_string_now "ALL WEAPON SKILLS: ~r~POOR~w~ (0)" {time} 24@

:WSKILL_612
wait 0
if 
  is_key_pressed 23@
goto_if_false @WSKILL_95
goto @WSKILL_612

:WSKILL_639
21@ = 0
if 
  23@ > 0
goto_if_false @WSKILL_687
if 
  is_key_pressed 23@
goto_if_false @WSKILL_687
21@ = 1

:WSKILL_687
return 

:WSKILL_689
gosub @WSKILL_1037
if 
  11@ >= 0
goto_if_false @WSKILL_1820
if 
  22@ == 1
goto_if_false @WSKILL_1859
16@ += 1
if 
  16@ > 2
goto_if_false @WSKILL_764
16@ = 0

:WSKILL_764
gosub @WSKILL_969
gosub @WSKILL_1533
return 

:WSKILL_780
gosub @WSKILL_1037
if 
  11@ >= 0
goto_if_false @WSKILL_1820
if 
  22@ == 1
goto_if_false @WSKILL_1859
16@ -= 1
if 
  0 > 16@
goto_if_false @WSKILL_855
16@ = 2

:WSKILL_855
gosub @WSKILL_969
gosub @WSKILL_1533
return 

:WSKILL_871
gosub @WSKILL_1037
if 
  11@ >= 0
goto_if_false @WSKILL_1820
add_int_lvar_to_int_lvar 13@ += 7@
gosub @WSKILL_1415
gosub @WSKILL_1533
return 

:WSKILL_920
gosub @WSKILL_1037
if 
  11@ >= 0
goto_if_false @WSKILL_1820
sub_int_lvar_from_int_lvar 13@ -= 7@
gosub @WSKILL_1415
gosub @WSKILL_1533
return 

:WSKILL_969
13@ = 0
if 
  16@ == 1
goto_if_false @WSKILL_1002
set_lvar_int_to_lvar_int 13@ = 14@

:WSKILL_1002
if 
  16@ == 2
goto_if_false @WSKILL_1028
set_lvar_int_to_lvar_int 13@ = 15@

:WSKILL_1028
gosub @WSKILL_1415
return 

:WSKILL_1037
10@ = get_current_char_weapon $PLAYER_ACTOR
11@ = -1
22@ = 0
16@ = 0
if and
  10@ >= 22
  34 >= 10@
goto_if_false @WSKILL_1256
set_lvar_int_to_lvar_int 11@ = 10@
11@ += 47
if 
  10@ == 32
goto_if_false @WSKILL_1131
11@ = 75

:WSKILL_1131
if 
  10@ >= 33
goto_if_false @WSKILL_1156
11@ = 79

:WSKILL_1156
12@ = get_float_stat 11@
cset_lvar_int_to_lvar_float 13@ =# 12@
if 
  32 >= 10@
goto_if_false @WSKILL_1256
22@ = 1
gosub @WSKILL_1258
if 
  is_int_lvar_greater_or_equal_to_int_lvar 13@ >= 14@
goto_if_false @WSKILL_1256
16@ = 1
if 
  is_int_lvar_greater_or_equal_to_int_lvar 13@ >= 15@
goto_if_false @WSKILL_1256
16@ = 2

:WSKILL_1256
return 

:WSKILL_1258
call_function_return 7617632 {numArgs} 2 {pop} 2 {args} 1 {var_funcRet} 10@ 17@ 
17@ += 52
14@ = read_memory 17@ {size} 4 {vp} False
call_function_return 7617632 {numArgs} 2 {pop} 2 {args} 2 {var_funcRet} 10@ 17@ 
17@ += 52
15@ = read_memory 17@ {size} 4 {vp} False
if and
  15@ > 0
  1000 >= 15@
goto_if_false @WSKILL_1369
goto @WSKILL_1377

:WSKILL_1369
15@ = 1000

:WSKILL_1377
if and
  14@ >= 0
  is_int_lvar_greater_or_equal_to_int_lvar 15@ >= 14@
goto_if_false @WSKILL_1405
return 

:WSKILL_1405
set_lvar_int_to_lvar_int 14@ = 15@
return 

:WSKILL_1415
if 
  0 > 13@
goto_if_false @WSKILL_1440
13@ = 0

:WSKILL_1440
if 
  13@ > 1000
goto_if_false @WSKILL_1467
13@ = 1000

:WSKILL_1467
cset_lvar_float_to_lvar_int 12@ =# 13@
set_float_stat 11@ {value} 12@
return 

:WSKILL_1485
11@ = 69

:WSKILL_1492
gosub @WSKILL_1415
11@ += 1
if 
  79 >= 11@
goto_if_false @WSKILL_1531
goto @WSKILL_1492

:WSKILL_1531
return 

:WSKILL_1533
if 
  8@ == 1
goto_if_false @WSKILL_1558
gosub @WSKILL_1560

:WSKILL_1558
return 

:WSKILL_1560
gosub @WSKILL_1037
if 
  11@ >= 0
goto_if_false @WSKILL_1820
18@ = get_label_pointer @WSKILL_2720
set_lvar_int_to_lvar_int 17@ = 10@
17@ -= 22
17@ *= 20
add_int_lvar_to_int_lvar 18@ += 17@
if 
  22@ == 1
goto_if_false @WSKILL_1768
19@ = get_label_pointer @WSKILL_2980
set_lvar_int_to_lvar_int 17@ = 16@
17@ *= 12
add_int_lvar_to_int_lvar 19@ += 17@
print_formatted_now "~y~%s~w~ - SKILL: ~g~%s~w~ (%d/1000)~n~GANGSTER at %d, HITMAN at %d" {time} 24@ {args} 18@ 19@ 13@ 14@ 15@ 
return 

:WSKILL_1768
print_formatted_now "~y~%s~w~ - SKILL: %d/1000 (no tiers)" {time} 24@ {args} 18@ 13@ 
return 

:WSKILL_1820
print_string_now "THIS WEAPON HAS NO SKILL LEVEL" {time} 24@
return 

:WSKILL_1859
print_string_now "THIS WEAPON HAS NO TIERS (RAW VALUE ONLY)" {time} 24@
return 

:WSKILL_1909
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Keys" {key} "NextTier"
goto_if_false @WSKILL_1978
set_lvar_int_to_lvar_int 0@ = 17@

:WSKILL_1978
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Keys" {key} "PrevTier"
goto_if_false @WSKILL_2047
set_lvar_int_to_lvar_int 1@ = 17@

:WSKILL_2047
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Keys" {key} "RaiseValue"
goto_if_false @WSKILL_2118
set_lvar_int_to_lvar_int 2@ = 17@

:WSKILL_2118
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Keys" {key} "LowerValue"
goto_if_false @WSKILL_2189
set_lvar_int_to_lvar_int 3@ = 17@

:WSKILL_2189
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Keys" {key} "ShowInfo"
goto_if_false @WSKILL_2258
set_lvar_int_to_lvar_int 4@ = 17@

:WSKILL_2258
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Keys" {key} "MaxAll"
goto_if_false @WSKILL_2325
set_lvar_int_to_lvar_int 5@ = 17@

:WSKILL_2325
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Keys" {key} "ResetAll"
goto_if_false @WSKILL_2394
set_lvar_int_to_lvar_int 6@ = 17@

:WSKILL_2394
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Keys" {key} "Modifier"
goto_if_false @WSKILL_2463
set_lvar_int_to_lvar_int 9@ = 17@

:WSKILL_2463
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Settings" {key} "Step"
goto_if_false @WSKILL_2550
if 
  17@ > 0
goto_if_false @WSKILL_2550
set_lvar_int_to_lvar_int 7@ = 17@

:WSKILL_2550
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Settings" {key} "ShowFeedback"
goto_if_false @WSKILL_2627
set_lvar_int_to_lvar_int 8@ = 17@

:WSKILL_2627
if 
  17@ = read_int_from_ini_file "cleo\WeaponSkillChanger.ini" {section} "Settings" {key} "TextTime"
goto_if_false @WSKILL_2718
if 
  17@ > 0
goto_if_false @WSKILL_2718
set_lvar_int_to_lvar_int 24@ = 17@

:WSKILL_2718
return 

:WSKILL_2720
hex
 "Pistol" 00 00 00 00 00 00 00 00 00 00 00 00 00 00 53 69 6C
 65 6E 63 65 64 20 50 69 73 74 6F 6C 00 00 00 00
 00 44 65 73 65 72 74 20 45 61 67 6C 65 00 00 00
 00 00 00 00 00 53 68 6F 74 67 75 6E 00 00 00 00
 00 00 00 00 00 00 00 00 00 53 61 77 6E 2D 6F 66
 66 20 53 68 6F 74 67 75 6E 00 00 00 00 43 6F 6D
 62 61 74 20 53 68 6F 74 67 75 6E 00 00 00 00 00
 00 4D 69 63 72 6F 20 53 4D 47 00 00 00 00 00 00
 00 00 00 00 00 53 4D 47 00 00 00 00 00 00 00 00
 00 00 00 00 00 00 00 00 00 41 4B 2D 34 37 00 00
 00 00 00 00 00 00 00 00 00 00 00 00 00 4D 34 00
 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00 00
 00 54 65 63 2D 39 00 00 00 00 00 00 00 00 00 00
 00 00 00 00 00 43 6F 75 6E 74 72 79 20 52 69 66
 6C 65 00 00 00 00 00 00 00 53 6E 69 70 65 72 20
 52 69 66 6C 65 00(8)
end

:WSKILL_2980
hex
 "POOR" 00 00 00 00 00 00 00 00 47 41 4E 47 53 54 45 52 00
 00 00 00 48 49 54 4D 41 4E 00(6)
end
