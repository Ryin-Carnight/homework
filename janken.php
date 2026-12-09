<?php 
	ini_set('display_errors', 1);
	error_reporting(E_ALL);
    $file_name = sys_get_temp_dir() . "/result.txt";
	if (!file_exists($file_name)) {
    	file_put_contents($file_name, "戦績,0,0,0,0" . PHP_EOL);
	}
?>
<?php

$vshand = $_GET["vshand"] ?? "";

$file = fopen($file_name, "r+");

$fight = fgets($file);

$split = explode(",", trim($fight));

$fight_all = (int)$split[1];
$win = (int)$split[2];
$lose = (int)$split[3];
$draw = (int)$split[4];
$youId   = "";
$IId  = "";
$D = "";


if(in_array($vshand, ["0", "1", "2"], true))
{
$cpuhand = random_int(0, 2);
$result = ((int)$vshand - $cpuhand + 3) % 3;

$split[1] = $fight_all + 1;

	if($result === 2){
	$win++;
	$split[2] = $win;
	[$youId, $IId, $D] = ["you-win", "Ilose", "君の勝ち!!!"];

	}else if($result === 1){
	$lose++;
	$split[3] = $lose;
	[$youId, $IId, $D] = ["you-lose", "Iwin", "君の負け!"];

	}else{
	$draw++;
	$split[4] = $draw;
	[$youId, $IId, $D] = ["you-draw", "Idraw", "あいこ!もう一回だ!!!"];

	}

}

$result = implode(",", $split);

rewind($file);
fwrite($file, $result . PHP_EOL);
ftruncate($file, ftell($file));

fclose($file);



?>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="style.css">
    <title>君もじゃんけんしよう</title>
</head>
<body>
<h1>さあ君も、Let's じゃんけん！！</h1>

<p>戦績:<?= $fight_all ?>戦<?= $win ?>勝<?= $lose ?>敗<?= $draw ?>分
</p>

<form method="get">
<div class="vshand">
<label for="rock"><input type="radio" name="vshand" id="rock" value="0">グー</label>
<span class="hand rock">石とは、壊れぬということである</span>
</div>
<div class="vshand">
<label for="scissors"><input type="radio" name="vshand" id="scissors" value="1">チョキ</label>
<span class="hand scissors">最も咬合力の高い生物と言っても過言ではない</span>
</div>
<div class="vshand">
<label for="paper"><input type="radio" name="vshand" id="paper" value="2">パー</label>
<span class="hand paper">紙が石を包み込むっていうけど、破れないわけなくない？紙は何にも勝てないよ</span>
</div>

<div class="buttons">
<button type ="submit" id="letsFight">この手で行く</button>
</div>
</form>

<?php if ($youId !== ""): ?>
<div id="<?= $youId ?>">
    <div id="<?= $IId ?>"><?= htmlspecialchars($D, ENT_QUOTES, "UTF-8") ?></div>
</div>
<?php endif; ?>

<script src="janken.js" defer>
</script>
</body>
</html>